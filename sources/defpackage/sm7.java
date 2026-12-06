package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class sm7 implements ia4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public ka4 F;
    public rm7[] G;
    public long[][] H;
    public int I;
    public final hmb a;
    public final int b;
    public final boolean c;
    public final r48 d;
    public final r48 e;
    public final r48 f;
    public final r48 g;
    public final ArrayDeque h;
    public final j6a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public ig9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public r48 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public sm7(hmb hmbVar, int i) {
        boolean z;
        byte b;
        this.a = hmbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ws5 ws5Var = ys5.b;
        this.m = ig9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new j6a();
        this.j = new ArrayList();
        this.g = new r48(16);
        this.h = new ArrayDeque();
        this.d = new r48(fod.a);
        this.e = new r48(6);
        this.f = new r48();
        this.s = -1;
        this.F = ka4.v;
        this.G = new rm7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.ja4 r44, defpackage.z21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm7.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        ig9 ig9Var;
        iva a = fqd.a(ja4Var, false);
        if (a != null) {
            ig9Var = ys5.u(a);
        } else {
            ws5 ws5Var = ys5.b;
            ig9Var = ig9.e;
        }
        this.m = ig9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        rm7[] rm7VarArr;
        this.h.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.k.clear();
        this.l.clear();
        if (j == 0) {
            if (this.n != 3) {
                this.n = (byte) 0;
                this.q = 0;
                return;
            }
            j6a j6aVar = this.i;
            j6aVar.a.clear();
            j6aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (rm7 rm7Var : this.G) {
            q9c q9cVar = rm7Var.b;
            int a = q9cVar.a(j2);
            if (a == -1) {
                a = q9cVar.b(j2);
            }
            rm7Var.g = a;
            ydc ydcVar = rm7Var.d;
            if (ydcVar != null) {
                ydcVar.b = false;
                ydcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(ka4 ka4Var) {
        if ((this.b & 16) == 0) {
            ka4Var = new dl4(ka4Var, this.a);
        }
        this.F = ka4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm7.g(long):void");
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
