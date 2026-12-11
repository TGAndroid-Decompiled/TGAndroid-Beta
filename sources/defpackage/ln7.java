package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class ln7 implements la4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public na4 F;
    public kn7[] G;
    public long[][] H;
    public int I;
    public final zmb a;
    public final int b;
    public final boolean c;
    public final o58 d;
    public final o58 e;
    public final o58 f;
    public final o58 g;
    public final ArrayDeque h;
    public final x6a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public dh9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public o58 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ln7(zmb zmbVar, int i) {
        boolean z;
        byte b;
        this.a = zmbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        zt5 zt5Var = bu5.b;
        this.m = dh9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new x6a();
        this.j = new ArrayList();
        this.g = new o58(16);
        this.h = new ArrayDeque();
        this.d = new o58(rod.a);
        this.e = new o58(6);
        this.f = new o58();
        this.s = -1;
        this.F = na4.v;
        this.G = new kn7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.ma4 r44, defpackage.e31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln7.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        dh9 dh9Var;
        yva a = rqd.a(ma4Var, false);
        if (a != null) {
            dh9Var = bu5.u(a);
        } else {
            zt5 zt5Var = bu5.b;
            dh9Var = dh9.e;
        }
        this.m = dh9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        kn7[] kn7VarArr;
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
            x6a x6aVar = this.i;
            x6aVar.a.clear();
            x6aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (kn7 kn7Var : this.G) {
            eac eacVar = kn7Var.b;
            int a = eacVar.a(j2);
            if (a == -1) {
                a = eacVar.b(j2);
            }
            kn7Var.g = a;
            nec necVar = kn7Var.d;
            if (necVar != null) {
                necVar.b = false;
                necVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(na4 na4Var) {
        if ((this.b & 16) == 0) {
            na4Var = new hl4(na4Var, this.a);
        }
        this.F = na4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln7.g(long):void");
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
