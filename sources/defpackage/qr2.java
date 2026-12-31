package defpackage;

import java.util.List;
public final class qr2 implements bca {
    public final wd9 a;
    public long b;

    public qr2(List list, List list2) {
        boolean z;
        tr5 p = vr5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new pr2((bca) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean d() {
        int i = 0;
        while (true) {
            wd9 wd9Var = this.a;
            if (i >= wd9Var.d) {
                return false;
            }
            if (((pr2) wd9Var.get(i)).a.d()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final long h() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            wd9 wd9Var = this.a;
            if (i >= wd9Var.d) {
                break;
            }
            long h = ((pr2) wd9Var.get(i)).a.h();
            if (h != Long.MIN_VALUE) {
                j = Math.min(j, h);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final boolean u(ie6 ie6Var) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long h = h();
            if (h == Long.MIN_VALUE) {
                return z3;
            }
            int i = 0;
            z = false;
            while (true) {
                wd9 wd9Var = this.a;
                if (i < wd9Var.d) {
                    long h2 = ((pr2) wd9Var.get(i)).a.h();
                    if (h2 != Long.MIN_VALUE && h2 <= ie6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (h2 == h || z2) {
                        z |= ((pr2) wd9Var.get(i)).a.u(ie6Var);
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
    public final long v() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            wd9 wd9Var = this.a;
            if (i >= wd9Var.d) {
                break;
            }
            pr2 pr2Var = (pr2) wd9Var.get(i);
            long v = pr2Var.a.v();
            vr5 vr5Var = pr2Var.b;
            if ((vr5Var.contains(1) || vr5Var.contains(2) || vr5Var.contains(4)) && v != Long.MIN_VALUE) {
                j = Math.min(j, v);
            }
            if (v != Long.MIN_VALUE) {
                j2 = Math.min(j2, v);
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
    public final void w(long j) {
        int i = 0;
        while (true) {
            wd9 wd9Var = this.a;
            if (i < wd9Var.d) {
                ((pr2) wd9Var.get(i)).w(j);
                i++;
            } else {
                return;
            }
        }
    }
}
