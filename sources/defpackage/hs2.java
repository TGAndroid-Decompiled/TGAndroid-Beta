package defpackage;

import java.util.List;
public final class hs2 implements cda {
    public final zd9 a;
    public long b;

    public hs2(List list, List list2) {
        boolean z;
        lr5 p = or5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new gs2((cda) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            zd9 zd9Var = this.a;
            if (i >= zd9Var.d) {
                break;
            }
            long e = ((gs2) zd9Var.get(i)).a.e();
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
            zd9 zd9Var = this.a;
            if (i >= zd9Var.d) {
                return false;
            }
            if (((gs2) zd9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean r(ce6 ce6Var) {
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
                zd9 zd9Var = this.a;
                if (i < zd9Var.d) {
                    long e2 = ((gs2) zd9Var.get(i)).a.e();
                    if (e2 != Long.MIN_VALUE && e2 <= ce6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (e2 == e || z2) {
                        z |= ((gs2) zd9Var.get(i)).a.r(ce6Var);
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
            zd9 zd9Var = this.a;
            if (i >= zd9Var.d) {
                break;
            }
            gs2 gs2Var = (gs2) zd9Var.get(i);
            long s = gs2Var.a.s();
            or5 or5Var = gs2Var.b;
            if ((or5Var.contains(1) || or5Var.contains(2) || or5Var.contains(4)) && s != Long.MIN_VALUE) {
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
            zd9 zd9Var = this.a;
            if (i < zd9Var.d) {
                ((gs2) zd9Var.get(i)).t(j);
                i++;
            } else {
                return;
            }
        }
    }
}
