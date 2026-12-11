package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class hac {
    public boolean A;
    public dh9 B;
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
    public dh9 m;
    public dh9 n;
    public dh9 o;
    public int p;
    public dh9 q;
    public dh9 r;
    public int s;
    public int t;
    public int u;
    public dh9 v;
    public gac w;
    public boolean x;
    public dh9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public hac() {
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        this.m = dh9Var;
        this.n = dh9Var;
        this.o = dh9Var;
        this.p = 0;
        this.q = dh9Var;
        this.r = dh9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = dh9Var;
        this.w = gac.d;
        this.x = false;
        this.y = dh9Var;
        this.z = 0;
        this.A = true;
        this.B = dh9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static dh9 e(String[] strArr) {
        yt5 p = bu5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(nkc.U(str));
        }
        return p.f();
    }

    public void a(fac facVar) {
        this.H.put(facVar.a, facVar);
    }

    public iac b() {
        return new iac(this);
    }

    public hac c() {
        this.H.clear();
        return this;
    }

    public final void d(iac iacVar) {
        this.a = iacVar.a;
        this.b = iacVar.b;
        this.c = iacVar.c;
        this.d = iacVar.d;
        this.e = iacVar.e;
        this.f = iacVar.f;
        this.g = iacVar.g;
        this.h = iacVar.h;
        this.i = iacVar.i;
        this.j = iacVar.j;
        this.k = iacVar.k;
        this.l = iacVar.l;
        this.n = iacVar.n;
        this.m = iacVar.m;
        this.o = iacVar.o;
        this.p = iacVar.p;
        this.q = iacVar.q;
        this.s = iacVar.s;
        this.r = iacVar.r;
        this.t = iacVar.t;
        this.u = iacVar.u;
        this.v = iacVar.v;
        this.w = iacVar.w;
        this.x = iacVar.x;
        this.y = iacVar.y;
        this.z = iacVar.A;
        this.A = iacVar.B;
        this.B = iacVar.z;
        this.C = iacVar.C;
        this.D = iacVar.D;
        this.E = iacVar.E;
        this.F = iacVar.F;
        this.G = iacVar.G;
        this.I = new HashSet(iacVar.I);
        this.H = new HashMap(iacVar.H);
    }
}
