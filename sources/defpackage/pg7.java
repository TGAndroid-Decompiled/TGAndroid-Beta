package defpackage;

import java.util.ArrayList;
public final class pg7 implements q93 {
    public static final jw2 b = new jw2(new g81(new p61((byte) 14), uy7.b), new g81(new p61((byte) 15), uy7.c));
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
            long j3 = ((r93) arrayList.get(i)).b;
            long j4 = ((r93) arrayList.get(i)).d;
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
    public final boolean b(r93 r93Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = r93Var.b;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        if (r93Var.c != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.f(z2);
        if (j2 <= j && j < r93Var.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((r93) arrayList.get(size)).b) {
                arrayList.add(size + 1, r93Var);
                return z3;
            }
        }
        arrayList.add(0, r93Var);
        return z3;
    }

    @Override
    public final b16 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((r93) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    r93 r93Var = (r93) arrayList.get(i);
                    if (j >= r93Var.b && j < r93Var.d) {
                        arrayList2.add(r93Var);
                    }
                    if (j < r93Var.b) {
                        break;
                    }
                }
                zq9 x = b16.x(b, arrayList2);
                z06 p = b16.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((r93) x.get(i2)).a);
                }
                return p.g();
            }
        }
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((r93) arrayList.get(0)).b) {
                long j2 = ((r93) arrayList.get(0)).b;
                for (int i = 0; i < arrayList.size(); i++) {
                    long j3 = ((r93) arrayList.get(i)).b;
                    long j4 = ((r93) arrayList.get(i)).d;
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
                int i2 = (j > ((r93) arrayList.get(i)).b ? 1 : (j == ((r93) arrayList.get(i)).b ? 0 : -1));
                if (i2 > 0 && j > ((r93) arrayList.get(i)).d) {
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
