package defpackage;

import java.util.List;
public final class st2 implements hja {
    public final gk9 a;
    public long b;

    public st2(List list, List list2) {
        boolean z;
        iv5 p = lv5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new rt2((hja) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean g() {
        int i = 0;
        while (true) {
            gk9 gk9Var = this.a;
            if (i >= gk9Var.d) {
                return false;
            }
            if (((rt2) gk9Var.get(i)).a.g()) {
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
            gk9 gk9Var = this.a;
            if (i >= gk9Var.d) {
                break;
            }
            long h = ((rt2) gk9Var.get(i)).a.h();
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
    public final boolean t(ei6 ei6Var) {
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
                gk9 gk9Var = this.a;
                if (i < gk9Var.d) {
                    long h2 = ((rt2) gk9Var.get(i)).a.h();
                    if (h2 != Long.MIN_VALUE && h2 <= ei6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (h2 == h || z2) {
                        z |= ((rt2) gk9Var.get(i)).a.t(ei6Var);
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
            gk9 gk9Var = this.a;
            if (i >= gk9Var.d) {
                break;
            }
            rt2 rt2Var = (rt2) gk9Var.get(i);
            long v = rt2Var.a.v();
            lv5 lv5Var = rt2Var.b;
            if ((lv5Var.contains(1) || lv5Var.contains(2) || lv5Var.contains(4)) && v != Long.MIN_VALUE) {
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
            gk9 gk9Var = this.a;
            if (i < gk9Var.d) {
                ((rt2) gk9Var.get(i)).w(j);
                i++;
            } else {
                return;
            }
        }
    }
}
