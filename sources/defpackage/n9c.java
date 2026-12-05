package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class n9c {
    public boolean A;
    public yf9 B;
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
    public yf9 m;
    public yf9 n;
    public yf9 o;
    public int p;
    public yf9 q;
    public yf9 r;
    public int s;
    public int t;
    public int u;
    public yf9 v;
    public m9c w;
    public boolean x;
    public yf9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public n9c() {
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.m = yf9Var;
        this.n = yf9Var;
        this.o = yf9Var;
        this.p = 0;
        this.q = yf9Var;
        this.r = yf9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = yf9Var;
        this.w = m9c.d;
        this.x = false;
        this.y = yf9Var;
        this.z = 0;
        this.A = true;
        this.B = yf9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static yf9 e(String[] strArr) {
        os5 p = rs5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(wjc.U(str));
        }
        return p.f();
    }

    public void a(l9c l9cVar) {
        this.H.put(l9cVar.a, l9cVar);
    }

    public o9c b() {
        return new o9c(this);
    }

    public n9c c() {
        this.H.clear();
        return this;
    }

    public final void d(o9c o9cVar) {
        this.a = o9cVar.a;
        this.b = o9cVar.b;
        this.c = o9cVar.c;
        this.d = o9cVar.d;
        this.e = o9cVar.e;
        this.f = o9cVar.f;
        this.g = o9cVar.g;
        this.h = o9cVar.h;
        this.i = o9cVar.i;
        this.j = o9cVar.j;
        this.k = o9cVar.k;
        this.l = o9cVar.l;
        this.n = o9cVar.n;
        this.m = o9cVar.m;
        this.o = o9cVar.o;
        this.p = o9cVar.p;
        this.q = o9cVar.q;
        this.s = o9cVar.s;
        this.r = o9cVar.r;
        this.t = o9cVar.t;
        this.u = o9cVar.u;
        this.v = o9cVar.v;
        this.w = o9cVar.w;
        this.x = o9cVar.x;
        this.y = o9cVar.y;
        this.z = o9cVar.A;
        this.A = o9cVar.B;
        this.B = o9cVar.z;
        this.C = o9cVar.C;
        this.D = o9cVar.D;
        this.E = o9cVar.E;
        this.F = o9cVar.F;
        this.G = o9cVar.G;
        this.I = new HashSet(o9cVar.I);
        this.H = new HashMap(o9cVar.H);
    }
}
