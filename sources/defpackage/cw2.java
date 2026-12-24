package defpackage;

import java.util.List;
public final class cw2 implements zqa {
    public final zq9 a;
    public long b;

    public cw2(List list, List list2) {
        boolean z;
        z06 p = b16.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new bw2((zqa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean f() {
        int i = 0;
        while (true) {
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                return false;
            }
            if (((bw2) zq9Var.get(i)).a.f()) {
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
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                break;
            }
            long h = ((bw2) zq9Var.get(i)).a.h();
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
    public final boolean t(fo6 fo6Var) {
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
                zq9 zq9Var = this.a;
                if (i < zq9Var.d) {
                    long h2 = ((bw2) zq9Var.get(i)).a.h();
                    if (h2 != Long.MIN_VALUE && h2 <= fo6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (h2 == h || z2) {
                        z |= ((bw2) zq9Var.get(i)).a.t(fo6Var);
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
            zq9 zq9Var = this.a;
            if (i >= zq9Var.d) {
                break;
            }
            bw2 bw2Var = (bw2) zq9Var.get(i);
            long v = bw2Var.a.v();
            b16 b16Var = bw2Var.b;
            if ((b16Var.contains(1) || b16Var.contains(2) || b16Var.contains(4)) && v != Long.MIN_VALUE) {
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
            zq9 zq9Var = this.a;
            if (i < zq9Var.d) {
                ((bw2) zq9Var.get(i)).w(j);
                i++;
            } else {
                return;
            }
        }
    }
}
