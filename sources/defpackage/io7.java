package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class io7 implements za4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public bb4 F;
    public ho7[] G;
    public long[][] H;
    public int I;
    public final kob a;
    public final int b;
    public final boolean c;
    public final p68 d;
    public final p68 e;
    public final p68 f;
    public final p68 g;
    public final ArrayDeque h;
    public final b8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public fi9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public p68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public io7(kob kobVar, int i) {
        boolean z;
        byte b;
        this.a = kobVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        uu5 uu5Var = wu5.b;
        this.m = fi9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new b8a();
        this.j = new ArrayList();
        this.g = new p68(16);
        this.h = new ArrayDeque();
        this.d = new p68(jqd.a);
        this.e = new p68(6);
        this.f = new p68();
        this.s = -1;
        this.F = bb4.v;
        this.G = new ho7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.ab4 r44, defpackage.e31 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io7.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        fi9 fi9Var;
        hxa a = jsd.a(ab4Var, false);
        if (a != null) {
            fi9Var = wu5.u(a);
        } else {
            uu5 uu5Var = wu5.b;
            fi9Var = fi9.e;
        }
        this.m = fi9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        ho7[] ho7VarArr;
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
            b8a b8aVar = this.i;
            b8aVar.a.clear();
            b8aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (ho7 ho7Var : this.G) {
            xbc xbcVar = ho7Var.b;
            int a = xbcVar.a(j2);
            if (a == -1) {
                a = xbcVar.b(j2);
            }
            ho7Var.g = a;
            ggc ggcVar = ho7Var.d;
            if (ggcVar != null) {
                ggcVar.b = false;
                ggcVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(bb4 bb4Var) {
        if ((this.b & 16) == 0) {
            bb4Var = new tl4(bb4Var, this.a);
        }
        this.F = bb4Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io7.g(long):void");
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
