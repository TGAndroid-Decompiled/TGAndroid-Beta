package defpackage;

import java.util.ArrayList;
public final class i47 implements x43 {
    public static final tr2 b = new tr2(new e51(new q31((byte) 14), am7.b), new e51(new q31((byte) 15), am7.c));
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
            long j3 = ((y43) arrayList.get(i)).b;
            long j4 = ((y43) arrayList.get(i)).d;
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
    public final boolean b(y43 y43Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = y43Var.b;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        if (y43Var.c != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        yye.f(z2);
        if (j2 <= j && j < y43Var.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((y43) arrayList.get(size)).b) {
                arrayList.add(size + 1, y43Var);
                return z3;
            }
        }
        arrayList.add(0, y43Var);
        return z3;
    }

    @Override
    public final op5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((y43) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    y43 y43Var = (y43) arrayList.get(i);
                    if (j >= y43Var.b && j < y43Var.d) {
                        arrayList2.add(y43Var);
                    }
                    if (j < y43Var.b) {
                        break;
                    }
                }
                rb9 w = op5.w(b, arrayList2);
                lp5 p = op5.p();
                for (int i2 = 0; i2 < w.d; i2++) {
                    p.d(((y43) w.get(i2)).a);
                }
                return p.f();
            }
        }
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((y43) arrayList.get(0)).b) {
                long j2 = ((y43) arrayList.get(0)).b;
                for (int i = 0; i < arrayList.size(); i++) {
                    long j3 = ((y43) arrayList.get(i)).b;
                    long j4 = ((y43) arrayList.get(i)).d;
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
                int i2 = (j > ((y43) arrayList.get(i)).b ? 1 : (j == ((y43) arrayList.get(i)).b ? 0 : -1));
                if (i2 > 0 && j > ((y43) arrayList.get(i)).d) {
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
