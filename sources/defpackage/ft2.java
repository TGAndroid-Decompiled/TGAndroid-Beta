package defpackage;

import java.util.List;
public final class ft2 implements oga {
    public final oh9 a;
    public long b;

    public ft2(List list, List list2) {
        boolean z;
        bv5 p = dv5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new et2((oga) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean f() {
        int i = 0;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                return false;
            }
            if (((et2) oh9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final long j() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                break;
            }
            long j2 = ((et2) oh9Var.get(i)).a.j();
            if (j2 != Long.MIN_VALUE) {
                j = Math.min(j, j2);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final boolean t(sh6 sh6Var) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long j = j();
            if (j == Long.MIN_VALUE) {
                return z3;
            }
            int i = 0;
            z = false;
            while (true) {
                oh9 oh9Var = this.a;
                if (i < oh9Var.d) {
                    long j2 = ((et2) oh9Var.get(i)).a.j();
                    if (j2 != Long.MIN_VALUE && j2 <= sh6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j2 == j || z2) {
                        z |= ((et2) oh9Var.get(i)).a.t(sh6Var);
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
    public final long u() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            oh9 oh9Var = this.a;
            if (i >= oh9Var.d) {
                break;
            }
            et2 et2Var = (et2) oh9Var.get(i);
            long u = et2Var.a.u();
            dv5 dv5Var = et2Var.b;
            if ((dv5Var.contains(1) || dv5Var.contains(2) || dv5Var.contains(4)) && u != Long.MIN_VALUE) {
                j = Math.min(j, u);
            }
            if (u != Long.MIN_VALUE) {
                j2 = Math.min(j2, u);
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
    public final void v(long j) {
        int i = 0;
        while (true) {
            oh9 oh9Var = this.a;
            if (i < oh9Var.d) {
                ((et2) oh9Var.get(i)).v(j);
                i++;
            } else {
                return;
            }
        }
    }
}
