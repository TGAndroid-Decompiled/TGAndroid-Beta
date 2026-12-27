package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class d6e {
    public boolean A;
    public tq9 B;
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
    public tq9 m;
    public tq9 n;
    public tq9 o;
    public int p;
    public tq9 q;
    public tq9 r;
    public int s;
    public int t;
    public int u;
    public tq9 v;
    public c6e w;
    public boolean x;
    public tq9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public d6e() {
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        this.m = tq9Var;
        this.n = tq9Var;
        this.o = tq9Var;
        this.p = 0;
        this.q = tq9Var;
        this.r = tq9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = tq9Var;
        this.w = c6e.d;
        this.x = false;
        this.y = tq9Var;
        this.z = 0;
        this.A = true;
        this.B = tq9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static tq9 e(String[] strArr) {
        r06 p = t06.p();
        for (String str : strArr) {
            str.getClass();
            p.c(ghe.Y(str));
        }
        return p.g();
    }

    public void a(b6e b6eVar) {
        this.H.put(b6eVar.a, b6eVar);
    }

    public e6e b() {
        return new e6e(this);
    }

    public d6e c() {
        this.H.clear();
        return this;
    }

    public final void d(e6e e6eVar) {
        this.a = e6eVar.a;
        this.b = e6eVar.b;
        this.c = e6eVar.c;
        this.d = e6eVar.d;
        this.e = e6eVar.e;
        this.f = e6eVar.f;
        this.g = e6eVar.g;
        this.h = e6eVar.h;
        this.i = e6eVar.i;
        this.j = e6eVar.j;
        this.k = e6eVar.k;
        this.l = e6eVar.l;
        this.n = e6eVar.n;
        this.m = e6eVar.m;
        this.o = e6eVar.o;
        this.p = e6eVar.p;
        this.q = e6eVar.q;
        this.s = e6eVar.s;
        this.r = e6eVar.r;
        this.t = e6eVar.t;
        this.u = e6eVar.u;
        this.v = e6eVar.v;
        this.w = e6eVar.w;
        this.x = e6eVar.x;
        this.y = e6eVar.y;
        this.z = e6eVar.A;
        this.A = e6eVar.B;
        this.B = e6eVar.z;
        this.C = e6eVar.C;
        this.D = e6eVar.D;
        this.E = e6eVar.E;
        this.F = e6eVar.F;
        this.G = e6eVar.G;
        this.I = new HashSet(e6eVar.I);
        this.H = new HashMap(e6eVar.H);
    }
}
