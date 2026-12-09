package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class nac {
    public boolean A;
    public mh9 B;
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
    public mh9 m;
    public mh9 n;
    public mh9 o;
    public int p;
    public mh9 q;
    public mh9 r;
    public int s;
    public int t;
    public int u;
    public mh9 v;
    public mac w;
    public boolean x;
    public mh9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public nac() {
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.m = mh9Var;
        this.n = mh9Var;
        this.o = mh9Var;
        this.p = 0;
        this.q = mh9Var;
        this.r = mh9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = mh9Var;
        this.w = mac.d;
        this.x = false;
        this.y = mh9Var;
        this.z = 0;
        this.A = true;
        this.B = mh9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static mh9 e(String[] strArr) {
        zt5 p = cu5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(wkc.U(str));
        }
        return p.f();
    }

    public void a(lac lacVar) {
        this.H.put(lacVar.a, lacVar);
    }

    public oac b() {
        return new oac(this);
    }

    public nac c() {
        this.H.clear();
        return this;
    }

    public final void d(oac oacVar) {
        this.a = oacVar.a;
        this.b = oacVar.b;
        this.c = oacVar.c;
        this.d = oacVar.d;
        this.e = oacVar.e;
        this.f = oacVar.f;
        this.g = oacVar.g;
        this.h = oacVar.h;
        this.i = oacVar.i;
        this.j = oacVar.j;
        this.k = oacVar.k;
        this.l = oacVar.l;
        this.n = oacVar.n;
        this.m = oacVar.m;
        this.o = oacVar.o;
        this.p = oacVar.p;
        this.q = oacVar.q;
        this.s = oacVar.s;
        this.r = oacVar.r;
        this.t = oacVar.t;
        this.u = oacVar.u;
        this.v = oacVar.v;
        this.w = oacVar.w;
        this.x = oacVar.x;
        this.y = oacVar.y;
        this.z = oacVar.A;
        this.A = oacVar.B;
        this.B = oacVar.z;
        this.C = oacVar.C;
        this.D = oacVar.D;
        this.E = oacVar.E;
        this.F = oacVar.F;
        this.G = oacVar.G;
        this.I = new HashSet(oacVar.I);
        this.H = new HashMap(oacVar.H);
    }
}
