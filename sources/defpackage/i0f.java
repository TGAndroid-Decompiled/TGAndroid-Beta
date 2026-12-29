package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class i0f {
    public boolean A;
    public gj9 B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int e;
    public int f;
    public int g;
    public int h;
    public gj9 m;
    public gj9 n;
    public gj9 o;
    public int p;
    public gj9 q;
    public gj9 r;
    public int s;
    public int t;
    public int u;
    public gj9 v;
    public h0f w;
    public boolean x;
    public gj9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public i0f() {
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        this.m = gj9Var;
        this.n = gj9Var;
        this.o = gj9Var;
        this.p = 0;
        this.q = gj9Var;
        this.r = gj9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = gj9Var;
        this.w = h0f.d;
        this.x = false;
        this.y = gj9Var;
        this.z = 0;
        this.A = true;
        this.B = gj9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static gj9 e(String[] strArr) {
        dv5 p = fv5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(lbf.Y(str));
        }
        return p.g();
    }

    public void a(g0f g0fVar) {
        this.H.put(g0fVar.a, g0fVar);
    }

    public j0f b() {
        return new j0f(this);
    }

    public i0f c() {
        this.H.clear();
        return this;
    }

    public final void d(j0f j0fVar) {
        this.a = j0fVar.a;
        this.b = j0fVar.b;
        this.c = j0fVar.c;
        this.d = j0fVar.d;
        this.e = j0fVar.e;
        this.f = j0fVar.f;
        this.g = j0fVar.g;
        this.h = j0fVar.h;
        this.i = j0fVar.i;
        this.j = j0fVar.j;
        this.k = j0fVar.k;
        this.l = j0fVar.l;
        this.n = j0fVar.n;
        this.m = j0fVar.m;
        this.o = j0fVar.o;
        this.p = j0fVar.p;
        this.q = j0fVar.q;
        this.s = j0fVar.s;
        this.r = j0fVar.r;
        this.t = j0fVar.t;
        this.u = j0fVar.u;
        this.v = j0fVar.v;
        this.w = j0fVar.w;
        this.x = j0fVar.x;
        this.y = j0fVar.y;
        this.z = j0fVar.A;
        this.A = j0fVar.B;
        this.B = j0fVar.z;
        this.C = j0fVar.C;
        this.D = j0fVar.D;
        this.E = j0fVar.E;
        this.F = j0fVar.F;
        this.G = j0fVar.G;
        this.I = new HashSet(j0fVar.I);
        this.H = new HashMap(j0fVar.H);
    }
}
