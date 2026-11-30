package defpackage;

import java.util.List;
public final class or2 implements bca {
    public final yc9 a;
    public long b;

    public or2(List list, List list2) {
        boolean z;
        pq5 p = sq5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new nr2((bca) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean e() {
        int i = 0;
        while (true) {
            yc9 yc9Var = this.a;
            if (i >= yc9Var.d) {
                return false;
            }
            if (((nr2) yc9Var.get(i)).a.e()) {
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
            yc9 yc9Var = this.a;
            if (i >= yc9Var.d) {
                break;
            }
            long f = ((nr2) yc9Var.get(i)).a.f();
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
    public final boolean r(fd6 fd6Var) {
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
                yc9 yc9Var = this.a;
                if (i < yc9Var.d) {
                    long f2 = ((nr2) yc9Var.get(i)).a.f();
                    if (f2 != Long.MIN_VALUE && f2 <= fd6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (f2 == f || z2) {
                        z |= ((nr2) yc9Var.get(i)).a.r(fd6Var);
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
            yc9 yc9Var = this.a;
            if (i >= yc9Var.d) {
                break;
            }
            nr2 nr2Var = (nr2) yc9Var.get(i);
            long s = nr2Var.a.s();
            sq5 sq5Var = nr2Var.b;
            if ((sq5Var.contains(1) || sq5Var.contains(2) || sq5Var.contains(4)) && s != Long.MIN_VALUE) {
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
            yc9 yc9Var = this.a;
            if (i < yc9Var.d) {
                ((nr2) yc9Var.get(i)).t(j);
                i++;
            } else {
                return;
            }
        }
    }
}
