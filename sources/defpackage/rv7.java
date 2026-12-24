package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class rv7 implements tf4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public vf4 F;
    public qv7[] G;
    public long[][] H;
    public int I;
    public final yyb a;
    public final int b;
    public final boolean c;
    public final ye8 d;
    public final ye8 e;
    public final ye8 f;
    public final ye8 g;
    public final ArrayDeque h;
    public final pha i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public zq9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public ye8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public rv7(yyb yybVar, int i) {
        boolean z;
        byte b;
        this.a = yybVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        bw4 bw4Var = b16.b;
        this.m = zq9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new pha();
        this.j = new ArrayList();
        this.g = new ye8(16);
        this.h = new ArrayDeque();
        this.d = new ye8(v3e.c);
        this.e = new ye8(6);
        this.f = new ye8();
        this.s = -1;
        this.F = vf4.v;
        this.G = new qv7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.uf4 r44, defpackage.w41 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        zq9 zq9Var;
        f7b a = w5e.a(uf4Var, false);
        if (a != null) {
            zq9Var = b16.u(a);
        } else {
            bw4 bw4Var = b16.b;
            zq9Var = zq9.e;
        }
        this.m = zq9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        qv7[] qv7VarArr;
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
            pha phaVar = this.i;
            phaVar.a.clear();
            phaVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (qv7 qv7Var : this.G) {
            wmc wmcVar = qv7Var.b;
            int a = wmcVar.a(j2);
            if (a == -1) {
                a = wmcVar.b(j2);
            }
            qv7Var.g = a;
            mrc mrcVar = qv7Var.d;
            if (mrcVar != null) {
                mrcVar.b = false;
                mrcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(vf4 vf4Var) {
        if ((this.b & 16) == 0) {
            vf4Var = new vq4(vf4Var, this.a);
        }
        this.F = vf4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.g(long):void");
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
