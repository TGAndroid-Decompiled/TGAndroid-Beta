package defpackage;

import java.util.List;
public final class aw2 implements zpa {
    public final zp9 a;
    public long b;

    public aw2(List list, List list2) {
        boolean z;
        v06 p = x06.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new zv2((zpa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean f() {
        int i = 0;
        while (true) {
            zp9 zp9Var = this.a;
            if (i >= zp9Var.d) {
                return false;
            }
            if (((zv2) zp9Var.get(i)).a.f()) {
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
            zp9 zp9Var = this.a;
            if (i >= zp9Var.d) {
                break;
            }
            long h = ((zv2) zp9Var.get(i)).a.h();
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
    public final boolean t(co6 co6Var) {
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
                zp9 zp9Var = this.a;
                if (i < zp9Var.d) {
                    long h2 = ((zv2) zp9Var.get(i)).a.h();
                    if (h2 != Long.MIN_VALUE && h2 <= co6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (h2 == h || z2) {
                        z |= ((zv2) zp9Var.get(i)).a.t(co6Var);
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
            zp9 zp9Var = this.a;
            if (i >= zp9Var.d) {
                break;
            }
            zv2 zv2Var = (zv2) zp9Var.get(i);
            long v = zv2Var.a.v();
            x06 x06Var = zv2Var.b;
            if ((x06Var.contains(1) || x06Var.contains(2) || x06Var.contains(4)) && v != Long.MIN_VALUE) {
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
            zp9 zp9Var = this.a;
            if (i < zp9Var.d) {
                ((zv2) zp9Var.get(i)).w(j);
                i++;
            } else {
                return;
            }
        }
    }
}
