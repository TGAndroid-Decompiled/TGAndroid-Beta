package defpackage;

import java.util.List;
public final class gt2 implements iia {
    public final gj9 a;
    public long b;

    public gt2(List list, List list2) {
        boolean z;
        dv5 p = fv5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new ft2((iia) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean f() {
        int i = 0;
        while (true) {
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                return false;
            }
            if (((ft2) gj9Var.get(i)).a.f()) {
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
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                break;
            }
            long j2 = ((ft2) gj9Var.get(i)).a.j();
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
    public final boolean t(wh6 wh6Var) {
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
                gj9 gj9Var = this.a;
                if (i < gj9Var.d) {
                    long j2 = ((ft2) gj9Var.get(i)).a.j();
                    if (j2 != Long.MIN_VALUE && j2 <= wh6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j2 == j || z2) {
                        z |= ((ft2) gj9Var.get(i)).a.t(wh6Var);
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
            gj9 gj9Var = this.a;
            if (i >= gj9Var.d) {
                break;
            }
            ft2 ft2Var = (ft2) gj9Var.get(i);
            long u = ft2Var.a.u();
            fv5 fv5Var = ft2Var.b;
            if ((fv5Var.contains(1) || fv5Var.contains(2) || fv5Var.contains(4)) && u != Long.MIN_VALUE) {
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
            gj9 gj9Var = this.a;
            if (i < gj9Var.d) {
                ((ft2) gj9Var.get(i)).v(j);
                i++;
            } else {
                return;
            }
        }
    }
}
