package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class e7c {
    public boolean A;
    public ce9 B;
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
    public ce9 m;
    public ce9 n;
    public ce9 o;
    public int p;
    public ce9 q;
    public ce9 r;
    public int s;
    public int t;
    public int u;
    public ce9 v;
    public d7c w;
    public boolean x;
    public ce9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public e7c() {
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        this.m = ce9Var;
        this.n = ce9Var;
        this.o = ce9Var;
        this.p = 0;
        this.q = ce9Var;
        this.r = ce9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = ce9Var;
        this.w = d7c.d;
        this.x = false;
        this.y = ce9Var;
        this.z = 0;
        this.A = true;
        this.B = ce9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static ce9 e(String[] strArr) {
        mr5 p = pr5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(jhc.U(str));
        }
        return p.f();
    }

    public void a(c7c c7cVar) {
        this.H.put(c7cVar.a, c7cVar);
    }

    public f7c b() {
        return new f7c(this);
    }

    public e7c c() {
        this.H.clear();
        return this;
    }

    public final void d(f7c f7cVar) {
        this.a = f7cVar.a;
        this.b = f7cVar.b;
        this.c = f7cVar.c;
        this.d = f7cVar.d;
        this.e = f7cVar.e;
        this.f = f7cVar.f;
        this.g = f7cVar.g;
        this.h = f7cVar.h;
        this.i = f7cVar.i;
        this.j = f7cVar.j;
        this.k = f7cVar.k;
        this.l = f7cVar.l;
        this.n = f7cVar.n;
        this.m = f7cVar.m;
        this.o = f7cVar.o;
        this.p = f7cVar.p;
        this.q = f7cVar.q;
        this.s = f7cVar.s;
        this.r = f7cVar.r;
        this.t = f7cVar.t;
        this.u = f7cVar.u;
        this.v = f7cVar.v;
        this.w = f7cVar.w;
        this.x = f7cVar.x;
        this.y = f7cVar.y;
        this.z = f7cVar.A;
        this.A = f7cVar.B;
        this.B = f7cVar.z;
        this.C = f7cVar.C;
        this.D = f7cVar.D;
        this.E = f7cVar.E;
        this.F = f7cVar.F;
        this.G = f7cVar.G;
        this.I = new HashSet(f7cVar.I);
        this.H = new HashMap(f7cVar.H);
    }
}
