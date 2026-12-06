package defpackage;

import java.util.ArrayList;
public final class t77 implements r63 {
    public static final kt2 b = new kt2(new h61(new t41((byte) 14), jp7.b), new h61(new t41((byte) 15), jp7.c));
    public final ArrayList a = new ArrayList();

    @Override
    public final long a(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((s63) arrayList.get(i)).b;
            long j4 = ((s63) arrayList.get(i)).d;
            if (j < j3) {
                if (j2 == -9223372036854775807L) {
                    j2 = j3;
                } else {
                    j2 = Math.min(j2, j3);
                }
            } else {
                if (j < j4) {
                    if (j2 == -9223372036854775807L) {
                        j2 = j4;
                    } else {
                        j2 = Math.min(j2, j4);
                    }
                }
                i++;
            }
        }
        if (j2 != -9223372036854775807L) {
            return j2;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean b(s63 s63Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = s63Var.b;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        if (s63Var.c != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        u4f.f(z2);
        if (j2 <= j && j < s63Var.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((s63) arrayList.get(size)).b) {
                arrayList.add(size + 1, s63Var);
                return z3;
            }
        }
        arrayList.add(0, s63Var);
        return z3;
    }

    @Override
    public final ys5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((s63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    s63 s63Var = (s63) arrayList.get(i);
                    if (j >= s63Var.b && j < s63Var.d) {
                        arrayList2.add(s63Var);
                    }
                    if (j < s63Var.b) {
                        break;
                    }
                }
                ig9 w = ys5.w(b, arrayList2);
                vs5 p = ys5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((s63) w.get(i2)).a);
                }
                return p.f();
            }
        }
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((s63) arrayList.get(0)).b) {
                long j2 = ((s63) arrayList.get(0)).b;
                for (int i = 0; i < arrayList.size(); i++) {
                    long j3 = ((s63) arrayList.get(i)).b;
                    long j4 = ((s63) arrayList.get(i)).d;
                    if (j4 <= j) {
                        j2 = Math.max(j2, j4);
                    } else if (j3 > j) {
                        break;
                    } else {
                        j2 = Math.max(j2, j3);
                    }
                }
                return j2;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                int i2 = (j > ((s63) arrayList.get(i)).b ? 1 : (j == ((s63) arrayList.get(i)).b ? 0 : -1));
                if (i2 > 0 && j > ((s63) arrayList.get(i)).d) {
                    arrayList.remove(i);
                    i--;
                } else if (i2 < 0) {
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }
}
