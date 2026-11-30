package defpackage;

import android.util.SparseArray;
public final class p31 implements p84 {
    public static final w11 s = new Object();
    public final n84 a;
    public final int b;
    public final ip4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public th2 f;
    public long h;
    public k1a n;
    public ip4[] r;

    public p31(n84 n84Var, int i, ip4 ip4Var) {
        this.a = n84Var;
        this.b = i;
        this.c = ip4Var;
    }

    @Override
    public final void D() {
        SparseArray sparseArray = this.d;
        ip4[] ip4VarArr = new ip4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            ip4 ip4Var = ((n31) sparseArray.valueAt(i)).d;
            ip4Var.getClass();
            ip4VarArr[i] = ip4Var;
        }
        this.r = ip4VarArr;
    }

    public final ai2 a() {
        k1a k1aVar = this.n;
        if (k1aVar instanceof ai2) {
            return (ai2) k1aVar;
        }
        if (k1aVar instanceof ym6) {
            return ((ym6) k1aVar).a;
        }
        return null;
    }

    public final void b(th2 th2Var, long j, long j2) {
        this.f = th2Var;
        this.h = j2;
        boolean z = this.e;
        n84 n84Var = this.a;
        if (!z) {
            n84Var.f(this);
            if (j != -9223372036854775807L) {
                n84Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        n84Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                n31 n31Var = (n31) sparseArray.valueAt(i);
                if (th2Var == null) {
                    n31Var.e = n31Var.c;
                } else {
                    n31Var.f = j2;
                    o4c V = th2Var.V(n31Var.a);
                    n31Var.e = V;
                    ip4 ip4Var = n31Var.d;
                    if (ip4Var != null) {
                        V.g(ip4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final o4c e0(int i, int i2) {
        boolean z;
        ip4 ip4Var;
        SparseArray sparseArray = this.d;
        n31 n31Var = (n31) sparseArray.get(i);
        if (n31Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
            if (i2 == this.b) {
                ip4Var = this.c;
            } else {
                ip4Var = null;
            }
            n31Var = new n31(i, i2, ip4Var);
            th2 th2Var = this.f;
            long j = this.h;
            if (th2Var == null) {
                n31Var.e = n31Var.c;
            } else {
                n31Var.f = j;
                o4c V = th2Var.V(i2);
                n31Var.e = V;
                ip4 ip4Var2 = n31Var.d;
                if (ip4Var2 != null) {
                    V.g(ip4Var2);
                }
            }
            sparseArray.put(i, n31Var);
        }
        return n31Var;
    }

    @Override
    public final void m0(k1a k1aVar) {
        this.n = k1aVar;
    }
}
