package defpackage;

import java.util.ArrayList;
public final class i97 implements l63 {
    public static final mt2 b = new mt2(new w61(new g51((byte) 14), lr7.b), new w61(new g51((byte) 15), lr7.c));
    public final ArrayList a = new ArrayList();

    @Override
    public final dv5 C(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((m63) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    m63 m63Var = (m63) arrayList.get(i);
                    if (j >= m63Var.b && j < m63Var.d) {
                        arrayList2.add(m63Var);
                    }
                    if (j < m63Var.b) {
                        break;
                    }
                }
                oh9 x = dv5.x(b, arrayList2);
                bv5 p = dv5.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((m63) x.get(i2)).a);
                }
                return p.g();
            }
        }
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final long W(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((m63) arrayList.get(0)).b) {
                long j2 = ((m63) arrayList.get(0)).b;
                for (int i = 0; i < arrayList.size(); i++) {
                    long j3 = ((m63) arrayList.get(i)).b;
                    long j4 = ((m63) arrayList.get(i)).d;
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
            long j3 = ((m63) arrayList.get(i)).b;
            long j4 = ((m63) arrayList.get(i)).d;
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
    public final boolean j(m63 m63Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = m63Var.b;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        if (m63Var.c != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        evh.f(z2);
        if (j2 <= j && j < m63Var.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((m63) arrayList.get(size)).b) {
                arrayList.add(size + 1, m63Var);
                return z3;
            }
        }
        arrayList.add(0, m63Var);
        return z3;
    }

    @Override
    public final void n0(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                int i2 = (j > ((m63) arrayList.get(i)).b ? 1 : (j == ((m63) arrayList.get(i)).b ? 0 : -1));
                if (i2 > 0 && j > ((m63) arrayList.get(i)).d) {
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
