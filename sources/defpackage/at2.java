package defpackage;

import java.util.List;
public final class at2 implements vda {
    public final te9 a;
    public long b;

    public at2(List list, List list2) {
        boolean z;
        hs5 p = ks5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new zs2((vda) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            te9 te9Var = this.a;
            if (i >= te9Var.d) {
                break;
            }
            long e = ((zs2) te9Var.get(i)).a.e();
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
    public final boolean f() {
        int i = 0;
        while (true) {
            te9 te9Var = this.a;
            if (i >= te9Var.d) {
                return false;
            }
            if (((zs2) te9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean r(ye6 ye6Var) {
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
                te9 te9Var = this.a;
                if (i < te9Var.d) {
                    long e2 = ((zs2) te9Var.get(i)).a.e();
                    if (e2 != Long.MIN_VALUE && e2 <= ye6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (e2 == e || z2) {
                        z |= ((zs2) te9Var.get(i)).a.r(ye6Var);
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
            te9 te9Var = this.a;
            if (i >= te9Var.d) {
                break;
            }
            zs2 zs2Var = (zs2) te9Var.get(i);
            long s = zs2Var.a.s();
            ks5 ks5Var = zs2Var.b;
            if ((ks5Var.contains(1) || ks5Var.contains(2) || ks5Var.contains(4)) && s != Long.MIN_VALUE) {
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
    public final void u(long j) {
        int i = 0;
        while (true) {
            te9 te9Var = this.a;
            if (i < te9Var.d) {
                ((zs2) te9Var.get(i)).u(j);
                i++;
            } else {
                return;
            }
        }
    }
}
