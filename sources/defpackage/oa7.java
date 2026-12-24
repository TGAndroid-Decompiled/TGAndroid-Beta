package defpackage;

import java.util.ArrayList;
public final class oa7 implements e73 {
    public static final yt2 b = new yt2(new m61(new v41((byte) 14), is7.b), new m61(new v41((byte) 15), is7.c));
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
            long j3 = ((f73) arrayList.get(i)).b;
            long j4 = ((f73) arrayList.get(i)).d;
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
    public final boolean b(f73 f73Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = f73Var.b;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        if (f73Var.c != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        vaf.f(z2);
        if (j2 <= j && j < f73Var.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((f73) arrayList.get(size)).b) {
                arrayList.add(size + 1, f73Var);
                return z3;
            }
        }
        arrayList.add(0, f73Var);
        return z3;
    }

    @Override
    public final lv5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((f73) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    f73 f73Var = (f73) arrayList.get(i);
                    if (j >= f73Var.b && j < f73Var.d) {
                        arrayList2.add(f73Var);
                    }
                    if (j < f73Var.b) {
                        break;
                    }
                }
                gk9 w = lv5.w(b, arrayList2);
                iv5 p = lv5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((f73) w.get(i2)).a);
                }
                return p.f();
            }
        }
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((f73) arrayList.get(0)).b) {
                long j2 = ((f73) arrayList.get(0)).b;
                for (int i = 0; i < arrayList.size(); i++) {
                    long j3 = ((f73) arrayList.get(i)).b;
                    long j4 = ((f73) arrayList.get(i)).d;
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
                int i2 = (j > ((f73) arrayList.get(i)).b ? 1 : (j == ((f73) arrayList.get(i)).b ? 0 : -1));
                if (i2 > 0 && j > ((f73) arrayList.get(i)).d) {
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
