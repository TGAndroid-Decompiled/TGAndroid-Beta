package defpackage;

import java.util.List;
public final class et2 implements nfa {
    public final ig9 a;
    public long b;

    public et2(List list, List list2) {
        boolean z;
        vs5 p = ys5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new dt2((nfa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean e() {
        int i = 0;
        while (true) {
            ig9 ig9Var = this.a;
            if (i >= ig9Var.d) {
                return false;
            }
            if (((dt2) ig9Var.get(i)).a.e()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final long g() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ig9 ig9Var = this.a;
            if (i >= ig9Var.d) {
                break;
            }
            long g = ((dt2) ig9Var.get(i)).a.g();
            if (g != Long.MIN_VALUE) {
                j = Math.min(j, g);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final boolean r(nf6 nf6Var) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long g = g();
            if (g == Long.MIN_VALUE) {
                return z3;
            }
            int i = 0;
            z = false;
            while (true) {
                ig9 ig9Var = this.a;
                if (i < ig9Var.d) {
                    long g2 = ((dt2) ig9Var.get(i)).a.g();
                    if (g2 != Long.MIN_VALUE && g2 <= nf6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (g2 == g || z2) {
                        z |= ((dt2) ig9Var.get(i)).a.r(nf6Var);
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
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            ig9 ig9Var = this.a;
            if (i >= ig9Var.d) {
                break;
            }
            dt2 dt2Var = (dt2) ig9Var.get(i);
            long s = dt2Var.a.s();
            ys5 ys5Var = dt2Var.b;
            if ((ys5Var.contains(1) || ys5Var.contains(2) || ys5Var.contains(4)) && s != Long.MIN_VALUE) {
                j = Math.min(j, s);
            }
            if (s != Long.MIN_VALUE) {
                j2 = Math.min(j2, s);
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
    public final void t(long j) {
        int i = 0;
        while (true) {
            ig9 ig9Var = this.a;
            if (i < ig9Var.d) {
                ((dt2) ig9Var.get(i)).t(j);
                i++;
            } else {
                return;
            }
        }
    }
}
