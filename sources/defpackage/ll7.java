package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class ll7 implements l94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public n94 F;
    public kl7[] G;
    public long[][] H;
    public int I;
    public final sjb a;
    public final int b;
    public final boolean c;
    public final m28 d;
    public final m28 e;
    public final m28 f;
    public final m28 g;
    public final ArrayDeque h;
    public final a4a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public ce9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public m28 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ll7(sjb sjbVar, int i) {
        boolean z;
        byte b;
        this.a = sjbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        nr5 nr5Var = pr5.b;
        this.m = ce9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new a4a();
        this.j = new ArrayList();
        this.g = new m28(16);
        this.h = new ArrayDeque();
        this.d = new m28(kld.a);
        this.e = new m28(6);
        this.f = new m28();
        this.s = -1;
        this.F = n94.v;
        this.G = new kl7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.m94 r44, defpackage.h21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll7.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        ce9 ce9Var;
        tsa a = lnd.a(m94Var, false);
        if (a != null) {
            ce9Var = pr5.u(a);
        } else {
            nr5 nr5Var = pr5.b;
            ce9Var = ce9.e;
        }
        this.m = ce9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        kl7[] kl7VarArr;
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
            a4a a4aVar = this.i;
            a4aVar.a.clear();
            a4aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (kl7 kl7Var : this.G) {
            b7c b7cVar = kl7Var.b;
            int a = b7cVar.a(j2);
            if (a == -1) {
                a = b7cVar.b(j2);
            }
            kl7Var.g = a;
            ibc ibcVar = kl7Var.d;
            if (ibcVar != null) {
                ibcVar.b = false;
                ibcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(n94 n94Var) {
        if ((this.b & 16) == 0) {
            n94Var = new wj4(n94Var, this.a);
        }
        this.F = n94Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll7.g(long):void");
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
