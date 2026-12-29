package defpackage;

import java.util.ArrayList;
public final class oa7 implements m63 {
    public static final nt2 b = new nt2(new x61(new h51((byte) 14), qs7.b), new x61(new h51((byte) 15), qs7.c));
    public final ArrayList a = new ArrayList();

    @Override
    public final fv5 C(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((n63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    n63 n63Var = (n63) arrayList.get(i);
                    if (j >= n63Var.b && j < n63Var.d) {
                        arrayList2.add(n63Var);
                    }
                    if (j < n63Var.b) {
                        break;
                    }
                }
                gj9 x = fv5.x(b, arrayList2);
                dv5 p = fv5.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((n63) x.get(i2)).a);
                }
                return p.g();
            }
        }
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final long T(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((n63) arrayList.get(0)).b) {
                long j2 = ((n63) arrayList.get(0)).b;
                for (int i = 0; i < arrayList.size(); i++) {
                    long j3 = ((n63) arrayList.get(i)).b;
                    long j4 = ((n63) arrayList.get(i)).d;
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
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long f(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((n63) arrayList.get(i)).b;
            long j4 = ((n63) arrayList.get(i)).d;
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
    public final boolean j(n63 n63Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = n63Var.b;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        if (n63Var.c != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.f(z2);
        if (j2 <= j && j < n63Var.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((n63) arrayList.get(size)).b) {
                arrayList.add(size + 1, n63Var);
                return z3;
            }
        }
        arrayList.add(0, n63Var);
        return z3;
    }

    @Override
    public final void m0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                int i2 = (j > ((n63) arrayList.get(i)).b ? 1 : (j == ((n63) arrayList.get(i)).b ? 0 : -1));
                if (i2 > 0 && j > ((n63) arrayList.get(i)).d) {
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
