package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d15 {
    public final int a;
    public final long b;
    public final long c;
    public TL_stars.StarGift d;
    public ysc e;
    public vsc f;
    public wsc g;
    public ArrayList h;
    public int i;

    public d15(int i, TL_stars.StarGift starGift, usc uscVar, ysc yscVar) {
        long j;
        this.a = i;
        this.d = starGift;
        this.e = yscVar;
        this.b = starGift.id;
        TLRPC.Document document = starGift.sticker;
        if (document != null) {
            j = document.id;
        } else {
            j = 0;
        }
        this.c = j;
        a(uscVar);
    }

    public final boolean a(usc uscVar) {
        int i;
        if (uscVar instanceof vsc) {
            vsc vscVar = (vsc) uscVar;
            if (f()) {
                i = Integer.MAX_VALUE;
            } else {
                vsc vscVar2 = this.f;
                if (vscVar2 != null) {
                    i = vscVar2.version;
                } else {
                    i = 0;
                }
            }
            if (vscVar.version > i) {
                this.f = vscVar;
                h();
                return true;
            }
        } else if ((uscVar instanceof wsc) && !f()) {
            this.g = (wsc) uscVar;
            return true;
        }
        return false;
    }

    public final long b(int i) {
        ArrayList<hsb> arrayList;
        vsc vscVar = this.f;
        if (vscVar != null && (arrayList = vscVar.bid_levels) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                hsb hsbVar = arrayList.get(i2);
                i2++;
                hsb hsbVar2 = hsbVar;
                if (i <= hsbVar2.pos) {
                    return hsbVar2.amount;
                }
            }
            return e();
        }
        return e();
    }

    public final int c(int i, long j) {
        ArrayList<hsb> arrayList;
        vsc vscVar = this.f;
        if (vscVar != null && (arrayList = vscVar.bid_levels) != null) {
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                hsb hsbVar = arrayList.get(i3);
                i3++;
                hsb hsbVar2 = hsbVar;
                long j2 = hsbVar2.amount;
                if (j <= j2 && (j != j2 || i > hsbVar2.date)) {
                    i2 = hsbVar2.pos;
                } else {
                    return hsbVar2.pos;
                }
            }
            return i2 + 1;
        }
        return -1;
    }

    public final int d() {
        ysc yscVar = this.e;
        if (yscVar.returned) {
            return 3;
        }
        if (yscVar.bid_amount == 0) {
            return 4;
        }
        if (this.i <= this.d.gifts_per_round) {
            return 1;
        }
        return 2;
    }

    public final long e() {
        vsc vscVar = this.f;
        if (vscVar != null) {
            long j = this.e.min_bid_amount;
            if (j > 0) {
                return Math.max(vscVar.min_bid_amount, j);
            }
        }
        long j2 = this.e.min_bid_amount;
        if (j2 > 0) {
            return j2;
        }
        if (vscVar == null) {
            return 0L;
        }
        return vscVar.min_bid_amount;
    }

    public final boolean f() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    public final boolean g(int i) {
        if (this.d.auction_start_date > i) {
            return true;
        }
        return false;
    }

    public final void h() {
        vsc vscVar = this.f;
        int i = -1;
        if (vscVar != null) {
            if (vscVar.top_bidders != null) {
                long e = t9f.h(this.a).e();
                for (int i2 = 0; i2 < this.f.top_bidders.size(); i2++) {
                    if (e == this.f.top_bidders.get(i2).longValue()) {
                        i = i2 + 1;
                        break;
                    }
                }
            }
            ysc yscVar = this.e;
            long j = yscVar.bid_amount;
            if (j > 0 && !yscVar.returned) {
                i = c(yscVar.bid_date, j);
            }
        }
        this.i = i;
    }
}
