package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
public final class dk7 implements h94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public j94 F;
    public ck7[] G;
    public long[][] H;
    public int I;
    public final qhb a;
    public final int b;
    public final boolean c;
    public final n08 d;
    public final n08 e;
    public final n08 f;
    public final n08 g;
    public final ArrayDeque h;
    public final z1a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public bc9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public n08 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public dk7(qhb qhbVar, int i) {
        boolean z;
        byte b;
        this.a = qhbVar;
        this.b = i;
        if ((i & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        iq5 iq5Var = kq5.b;
        this.m = bc9.e;
        if ((i & 4) != 0) {
            b = 3;
        } else {
            b = 0;
        }
        this.n = b;
        this.i = new z1a();
        this.j = new ArrayList();
        this.g = new n08(16);
        this.h = new ArrayDeque();
        this.d = new n08(bjd.a);
        this.e = new n08(6);
        this.f = new n08();
        this.s = -1;
        this.F = j94.v;
        this.G = new ck7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    @Override
    public final int b(defpackage.i94 r44, defpackage.v21 r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk7.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        bc9 bc9Var;
        qqa a = ald.a(i94Var, false);
        if (a != null) {
            bc9Var = kq5.u(a);
        } else {
            iq5 iq5Var = kq5.b;
            bc9Var = bc9.e;
        }
        this.m = bc9Var;
        if (a != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        ck7[] ck7VarArr;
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
            z1a z1aVar = this.i;
            z1aVar.a.clear();
            z1aVar.b = (byte) 0;
            this.j.clear();
            return;
        }
        for (ck7 ck7Var : this.G) {
            z4c z4cVar = ck7Var.b;
            int a = z4cVar.a(j2);
            if (a == -1) {
                a = z4cVar.b(j2);
            }
            ck7Var.g = a;
            h9c h9cVar = ck7Var.d;
            if (h9cVar != null) {
                h9cVar.b = false;
                h9cVar.c = 0;
            }
        }
    }

    @Override
    public final List e() {
        return this.m;
    }

    @Override
    public final void f(j94 j94Var) {
        if ((this.b & 16) == 0) {
            j94Var = new bj4(j94Var, this.a);
        }
        this.F = j94Var;
    }

    public final void g(long r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk7.g(long):void");
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
