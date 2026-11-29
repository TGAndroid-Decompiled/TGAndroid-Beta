package defpackage;

import java.util.List;
public final class ks2 implements bba {
    public final bc9 a;
    public long b;

    public ks2(List list, List list2) {
        boolean z;
        hq5 p = kq5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new js2((bba) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean e() {
        int i = 0;
        while (true) {
            bc9 bc9Var = this.a;
            if (i >= bc9Var.d) {
                return false;
            }
            if (((js2) bc9Var.get(i)).a.e()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final long f() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            bc9 bc9Var = this.a;
            if (i >= bc9Var.d) {
                break;
            }
            long f = ((js2) bc9Var.get(i)).a.f();
            if (f != Long.MIN_VALUE) {
                j = Math.min(j, f);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final boolean s(wc6 wc6Var) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long f = f();
            if (f == Long.MIN_VALUE) {
                return z3;
            }
            int i = 0;
            z = false;
            while (true) {
                bc9 bc9Var = this.a;
                if (i < bc9Var.d) {
                    long f2 = ((js2) bc9Var.get(i)).a.f();
                    if (f2 != Long.MIN_VALUE && f2 <= wc6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (f2 == f || z2) {
                        z |= ((js2) bc9Var.get(i)).a.s(wc6Var);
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
            bc9 bc9Var = this.a;
            if (i >= bc9Var.d) {
                break;
            }
            js2 js2Var = (js2) bc9Var.get(i);
            long t = js2Var.a.t();
            kq5 kq5Var = js2Var.b;
            if ((kq5Var.contains(1) || kq5Var.contains(2) || kq5Var.contains(4)) && t != Long.MIN_VALUE) {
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
            bc9 bc9Var = this.a;
            if (i < bc9Var.d) {
                ((js2) bc9Var.get(i)).u(j);
                i++;
            } else {
                return;
            }
        }
    }
}
