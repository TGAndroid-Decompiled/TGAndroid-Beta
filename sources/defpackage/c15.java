package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class c15 {
    public final int a;
    public final long b;
    public final long c;
    public TL_stars.StarGift d;
    public gqc e;
    public dqc f;
    public eqc g;
    public ArrayList h;
    public int i;

    public c15(int i, TL_stars.StarGift starGift, cqc cqcVar, gqc gqcVar) {
        long j;
        this.a = i;
        this.d = starGift;
        this.e = gqcVar;
        this.b = starGift.id;
        TLRPC.Document document = starGift.sticker;
        if (document != null) {
            j = document.id;
        } else {
            j = 0;
        }
        this.c = j;
        a(cqcVar);
    }

    public final boolean a(cqc cqcVar) {
        int i;
        if (cqcVar instanceof dqc) {
            dqc dqcVar = (dqc) cqcVar;
            if (f()) {
                i = Integer.MAX_VALUE;
            } else {
                dqc dqcVar2 = this.f;
                if (dqcVar2 != null) {
                    i = dqcVar2.version;
                } else {
                    i = 0;
                }
            }
            if (dqcVar.version > i) {
                this.f = dqcVar;
                h();
                return true;
            }
        } else if ((cqcVar instanceof eqc) && !f()) {
            this.g = (eqc) cqcVar;
            return true;
        }
        return false;
    }

    public final long b(int i) {
        ArrayList<zpb> arrayList;
        dqc dqcVar = this.f;
        if (dqcVar != null && (arrayList = dqcVar.bid_levels) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                zpb zpbVar = arrayList.get(i2);
                i2++;
                zpb zpbVar2 = zpbVar;
                if (i <= zpbVar2.pos) {
                    return zpbVar2.amount;
                }
            }
            return e();
        }
        return e();
    }

    public final int c(int i, long j) {
        ArrayList<zpb> arrayList;
        dqc dqcVar = this.f;
        if (dqcVar != null && (arrayList = dqcVar.bid_levels) != null) {
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                zpb zpbVar = arrayList.get(i3);
                i3++;
                zpb zpbVar2 = zpbVar;
                long j2 = zpbVar2.amount;
                if (j <= j2 && (j != j2 || i > zpbVar2.date)) {
                    i2 = zpbVar2.pos;
                } else {
                    return zpbVar2.pos;
                }
            }
            return i2 + 1;
        }
        return -1;
    }

    public final int d() {
        gqc gqcVar = this.e;
        if (gqcVar.returned) {
            return 3;
        }
        if (gqcVar.bid_amount == 0) {
            return 4;
        }
        if (this.i <= this.d.gifts_per_round) {
            return 1;
        }
        return 2;
    }

    public final long e() {
        dqc dqcVar = this.f;
        if (dqcVar != null) {
            long j = this.e.min_bid_amount;
            if (j > 0) {
                return Math.max(dqcVar.min_bid_amount, j);
            }
        }
        long j2 = this.e.min_bid_amount;
        if (j2 > 0) {
            return j2;
        }
        if (dqcVar == null) {
            return 0L;
        }
        return dqcVar.min_bid_amount;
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
        dqc dqcVar = this.f;
        int i = -1;
        if (dqcVar != null) {
            if (dqcVar.top_bidders != null) {
                long e = b6f.h(this.a).e();
                for (int i2 = 0; i2 < this.f.top_bidders.size(); i2++) {
                    if (e == this.f.top_bidders.get(i2).longValue()) {
                        i = i2 + 1;
                        break;
                    }
                }
            }
            gqc gqcVar = this.e;
            long j = gqcVar.bid_amount;
            if (j > 0 && !gqcVar.returned) {
                i = c(gqcVar.bid_date, j);
            }
        }
        this.i = i;
    }
}
