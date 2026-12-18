package defpackage;

import java.util.ArrayList;
public final class cf7 implements m83 {
    public static final gv2 b = new gv2(new g71(new p51((byte) 14), jx7.b), new g71(new p51((byte) 15), jx7.c));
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
            long j3 = ((n83) arrayList.get(i)).b;
            long j4 = ((n83) arrayList.get(i)).d;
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
    public final boolean b(n83 n83Var, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        long j2 = n83Var.b;
        if (j2 != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        if (n83Var.c != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        nif.f(z2);
        if (j2 <= j && j < n83Var.d) {
            z3 = true;
        } else {
            z3 = false;
        }
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((n83) arrayList.get(size)).b) {
                arrayList.add(size + 1, n83Var);
                return z3;
            }
        }
        arrayList.add(0, n83Var);
        return z3;
    }

    @Override
    public final uz5 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((n83) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    n83 n83Var = (n83) arrayList.get(i);
                    if (j >= n83Var.b && j < n83Var.d) {
                        arrayList2.add(n83Var);
                    }
                    if (j < n83Var.b) {
                        break;
                    }
                }
                hp9 x = uz5.x(b, arrayList2);
                sz5 p = uz5.p();
                for (int i2 = 0; i2 < x.d; i2++) {
                    p.d(((n83) x.get(i2)).a);
                }
                return p.g();
            }
        }
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((n83) arrayList.get(0)).b) {
                long j2 = ((n83) arrayList.get(0)).b;
                for (int i = 0; i < arrayList.size(); i++) {
                    long j3 = ((n83) arrayList.get(i)).b;
                    long j4 = ((n83) arrayList.get(i)).d;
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
                int i2 = (j > ((n83) arrayList.get(i)).b ? 1 : (j == ((n83) arrayList.get(i)).b ? 0 : -1));
                if (i2 > 0 && j > ((n83) arrayList.get(i)).d) {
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
