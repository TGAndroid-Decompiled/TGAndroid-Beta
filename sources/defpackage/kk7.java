package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class kk7 implements p84 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public r84 F;
    public jk7[] G;
    public long[][] H;
    public int I;
    public final nib a;
    public final int b;
    public final boolean c;
    public final i18 d;
    public final i18 e;
    public final i18 f;
    public final i18 g;
    public final ArrayDeque h;
    public final y2a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public yc9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public i18 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public kk7(nib nibVar, int i) {
        boolean z;
        byte b;
        this.a = nibVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        qq5 qq5Var = sq5.b;
        this.m = yc9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new y2a();
        this.j = new ArrayList();
        this.g = new i18(16);
        this.h = new ArrayDeque();
        this.d = new i18(hkd.a);
        this.e = new i18(6);
        this.f = new i18();
        this.s = -1;
        this.F = r84.v;
        this.G = new jk7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.q84 r44, defpackage.w11 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk7.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        yc9 yc9Var;
        pra a = hmd.a(q84Var, false);
        if (a != null) {
            yc9Var = sq5.u(a);
        } else {
            qq5 qq5Var = sq5.b;
            yc9Var = yc9.e;
        }
        this.m = yc9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        jk7[] jk7VarArr;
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
            y2a y2aVar = this.i;
            y2aVar.a.clear();
            y2aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (jk7 jk7Var : this.G) {
            w5c w5cVar = jk7Var.b;
            int a = w5cVar.a(j2);
            if (a == -1) {
                a = w5cVar.b(j2);
            }
            jk7Var.g = a;
            dac dacVar = jk7Var.d;
            if (dacVar != null) {
                dacVar.b = false;
                dacVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(r84 r84Var) {
        if ((this.b & 16) == 0) {
            r84Var = new zi4(r84Var, this.a);
        }
        this.F = r84Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk7.g(long):void");
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
