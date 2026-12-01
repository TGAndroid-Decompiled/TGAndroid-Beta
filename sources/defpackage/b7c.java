package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class b7c {
    public boolean A;
    public zd9 B;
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
    public zd9 m;
    public zd9 n;
    public zd9 o;
    public int p;
    public zd9 q;
    public zd9 r;
    public int s;
    public int t;
    public int u;
    public zd9 v;
    public a7c w;
    public boolean x;
    public zd9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public b7c() {
        mr5 mr5Var = or5.b;
        zd9 zd9Var = zd9.e;
        this.m = zd9Var;
        this.n = zd9Var;
        this.o = zd9Var;
        this.p = 0;
        this.q = zd9Var;
        this.r = zd9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = zd9Var;
        this.w = a7c.d;
        this.x = false;
        this.y = zd9Var;
        this.z = 0;
        this.A = true;
        this.B = zd9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static zd9 e(String[] strArr) {
        lr5 p = or5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(ghc.U(str));
        }
        return p.f();
    }

    public void a(z6c z6cVar) {
        this.H.put(z6cVar.a, z6cVar);
    }

    public c7c b() {
        return new c7c(this);
    }

    public b7c c() {
        this.H.clear();
        return this;
    }

    public final void d(c7c c7cVar) {
        this.a = c7cVar.a;
        this.b = c7cVar.b;
        this.c = c7cVar.c;
        this.d = c7cVar.d;
        this.e = c7cVar.e;
        this.f = c7cVar.f;
        this.g = c7cVar.g;
        this.h = c7cVar.h;
        this.i = c7cVar.i;
        this.j = c7cVar.j;
        this.k = c7cVar.k;
        this.l = c7cVar.l;
        this.n = c7cVar.n;
        this.m = c7cVar.m;
        this.o = c7cVar.o;
        this.p = c7cVar.p;
        this.q = c7cVar.q;
        this.s = c7cVar.s;
        this.r = c7cVar.r;
        this.t = c7cVar.t;
        this.u = c7cVar.u;
        this.v = c7cVar.v;
        this.w = c7cVar.w;
        this.x = c7cVar.x;
        this.y = c7cVar.y;
        this.z = c7cVar.A;
        this.A = c7cVar.B;
        this.B = c7cVar.z;
        this.C = c7cVar.C;
        this.D = c7cVar.D;
        this.E = c7cVar.E;
        this.F = c7cVar.F;
        this.G = c7cVar.G;
        this.I = new HashSet(c7cVar.I);
        this.H = new HashMap(c7cVar.H);
    }
}
