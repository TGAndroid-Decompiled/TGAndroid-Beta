package defpackage;

import java.util.List;
public final class it2 implements aga {
    public final dh9 a;
    public long b;

    public it2(List list, List list2) {
        boolean z;
        yt5 p = bu5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new ht2((aga) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            dh9 dh9Var = this.a;
            if (i >= dh9Var.d) {
                break;
            }
            long e = ((ht2) dh9Var.get(i)).a.e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final boolean g() {
        int i = 0;
        while (true) {
            dh9 dh9Var = this.a;
            if (i >= dh9Var.d) {
                return false;
            }
            if (((ht2) dh9Var.get(i)).a.g()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean s(rg6 rg6Var) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long e = e();
            if (e == Long.MIN_VALUE) {
                return z3;
            }
            int i = 0;
            z = false;
            while (true) {
                dh9 dh9Var = this.a;
                if (i < dh9Var.d) {
                    long e2 = ((ht2) dh9Var.get(i)).a.e();
                    if (e2 != Long.MIN_VALUE && e2 <= rg6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (e2 == e || z2) {
                        z |= ((ht2) dh9Var.get(i)).a.s(rg6Var);
                    }
                    i++;
                } else {
                    z3 |= z;
                }
            }
        } while (z);
        return z3;
    }

    @Override
    public final long t() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            dh9 dh9Var = this.a;
            if (i >= dh9Var.d) {
                break;
            }
            ht2 ht2Var = (ht2) dh9Var.get(i);
            long t = ht2Var.a.t();
            bu5 bu5Var = ht2Var.b;
            if ((bu5Var.contains(1) || bu5Var.contains(2) || bu5Var.contains(4)) && t != Long.MIN_VALUE) {
                j = Math.min(j, t);
            }
            if (t != Long.MIN_VALUE) {
                j2 = Math.min(j2, t);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.b = j;
            return j;
        } else if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        } else {
            long j3 = this.b;
            if (j3 != -9223372036854775807L) {
                return j3;
            }
            return j2;
        }
    }

    @Override
    public final void u(long j) {
        int i = 0;
        while (true) {
            dh9 dh9Var = this.a;
            if (i < dh9Var.d) {
                ((ht2) dh9Var.get(i)).u(j);
                i++;
            } else {
                return;
            }
        }
    }
}
