package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ny4 {
    public final int a;
    public final long b;
    public final long c;
    public fwc d;
    public ixc e;
    public fxc f;
    public gxc g;
    public ArrayList h;
    public int i;

    public ny4(int i, fwc fwcVar, exc excVar, ixc ixcVar) {
        long j;
        this.a = i;
        this.d = fwcVar;
        this.e = ixcVar;
        this.b = fwcVar.id;
        TLRPC.Document document = fwcVar.sticker;
        if (document != null) {
            j = document.id;
        } else {
            j = 0;
        }
        this.c = j;
        a(excVar);
    }

    public final boolean a(exc excVar) {
        int i;
        if (excVar instanceof fxc) {
            fxc fxcVar = (fxc) excVar;
            if (f()) {
                i = Integer.MAX_VALUE;
            } else {
                fxc fxcVar2 = this.f;
                if (fxcVar2 != null) {
                    i = fxcVar2.version;
                } else {
                    i = 0;
                }
            }
            if (fxcVar.version > i) {
                this.f = fxcVar;
                h();
                return true;
            }
        } else if ((excVar instanceof gxc) && !f()) {
            this.g = (gxc) excVar;
            return true;
        }
        return false;
    }

    public final long b(int i) {
        ArrayList<xkb> arrayList;
        fxc fxcVar = this.f;
        if (fxcVar != null && (arrayList = fxcVar.bid_levels) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                xkb xkbVar = arrayList.get(i2);
                i2++;
                xkb xkbVar2 = xkbVar;
                if (i <= xkbVar2.pos) {
                    return xkbVar2.amount;
                }
            }
            return e();
        }
        return e();
    }

    public final int c(int i, long j) {
        ArrayList<xkb> arrayList;
        fxc fxcVar = this.f;
        if (fxcVar != null && (arrayList = fxcVar.bid_levels) != null) {
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                xkb xkbVar = arrayList.get(i3);
                i3++;
                xkb xkbVar2 = xkbVar;
                long j2 = xkbVar2.amount;
                if (j <= j2 && (j != j2 || i > xkbVar2.date)) {
                    i2 = xkbVar2.pos;
                } else {
                    return xkbVar2.pos;
                }
            }
            return i2 + 1;
        }
        return -1;
    }

    public final int d() {
        ixc ixcVar = this.e;
        if (ixcVar.returned) {
            return 3;
        }
        if (ixcVar.bid_amount == 0) {
            return 4;
        }
        if (this.i <= this.d.gifts_per_round) {
            return 1;
        }
        return 2;
    }

    public final long e() {
        fxc fxcVar = this.f;
        if (fxcVar != null) {
            long j = this.e.min_bid_amount;
            if (j > 0) {
                return Math.max(fxcVar.min_bid_amount, j);
            }
        }
        long j2 = this.e.min_bid_amount;
        if (j2 > 0) {
            return j2;
        }
        if (fxcVar == null) {
            return 0L;
        }
        return fxcVar.min_bid_amount;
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
        fxc fxcVar = this.f;
        int i = -1;
        if (fxcVar != null) {
            if (fxcVar.top_bidders != null) {
                long e = zhf.h(this.a).e();
                for (int i2 = 0; i2 < this.f.top_bidders.size(); i2++) {
                    if (e == this.f.top_bidders.get(i2).longValue()) {
                        i = i2 + 1;
                        break;
                    }
                }
            }
            ixc ixcVar = this.e;
            long j = ixcVar.bid_amount;
            if (j > 0 && !ixcVar.returned) {
                i = c(ixcVar.bid_date, j);
            }
        }
        this.i = i;
    }
}
