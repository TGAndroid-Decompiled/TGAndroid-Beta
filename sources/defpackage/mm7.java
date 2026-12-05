package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class mm7 implements ea4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public ga4 F;
    public lm7[] G;
    public long[][] H;
    public int I;
    public final zlb a;
    public final int b;
    public final boolean c;
    public final l48 d;
    public final l48 e;
    public final l48 f;
    public final l48 g;
    public final ArrayDeque h;
    public final z5a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public yf9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public l48 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public mm7(zlb zlbVar, int i) {
        boolean z;
        byte b;
        this.a = zlbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        ps5 ps5Var = rs5.b;
        this.m = yf9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new z5a();
        this.j = new ArrayList();
        this.g = new l48(16);
        this.h = new ArrayDeque();
        this.d = new l48(aod.a);
        this.e = new l48(6);
        this.f = new l48();
        this.s = -1;
        this.F = ga4.v;
        this.G = new lm7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.fa4 r44, defpackage.u21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        yf9 yf9Var;
        ava a = bqd.a(fa4Var, false);
        if (a != null) {
            yf9Var = rs5.u(a);
        } else {
            ps5 ps5Var = rs5.b;
            yf9Var = yf9.e;
        }
        this.m = yf9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        lm7[] lm7VarArr;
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
            z5a z5aVar = this.i;
            z5aVar.a.clear();
            z5aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (lm7 lm7Var : this.G) {
            k9c k9cVar = lm7Var.b;
            int a = k9cVar.a(j2);
            if (a == -1) {
                a = k9cVar.b(j2);
            }
            lm7Var.g = a;
            tdc tdcVar = lm7Var.d;
            if (tdcVar != null) {
                tdcVar.b = false;
                tdcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(ga4 ga4Var) {
        if ((this.b & 16) == 0) {
            ga4Var = new bl4(ga4Var, this.a);
        }
        this.F = ga4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.g(long):void");
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
