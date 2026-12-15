package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class hcc {
    public boolean A;
    public ii9 B;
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
    public ii9 m;
    public ii9 n;
    public ii9 o;
    public int p;
    public ii9 q;
    public ii9 r;
    public int s;
    public int t;
    public int u;
    public ii9 v;
    public gcc w;
    public boolean x;
    public ii9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public hcc() {
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        this.m = ii9Var;
        this.n = ii9Var;
        this.o = ii9Var;
        this.p = 0;
        this.q = ii9Var;
        this.r = ii9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = ii9Var;
        this.w = gcc.d;
        this.x = false;
        this.y = ii9Var;
        this.z = 0;
        this.A = true;
        this.B = ii9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static ii9 e(String[] strArr) {
        vu5 p = yu5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(nmc.U(str));
        }
        return p.f();
    }

    public void a(fcc fccVar) {
        this.H.put(fccVar.a, fccVar);
    }

    public icc b() {
        return new icc(this);
    }

    public hcc c() {
        this.H.clear();
        return this;
    }

    public final void d(icc iccVar) {
        this.a = iccVar.a;
        this.b = iccVar.b;
        this.c = iccVar.c;
        this.d = iccVar.d;
        this.e = iccVar.e;
        this.f = iccVar.f;
        this.g = iccVar.g;
        this.h = iccVar.h;
        this.i = iccVar.i;
        this.j = iccVar.j;
        this.k = iccVar.k;
        this.l = iccVar.l;
        this.n = iccVar.n;
        this.m = iccVar.m;
        this.o = iccVar.o;
        this.p = iccVar.p;
        this.q = iccVar.q;
        this.s = iccVar.s;
        this.r = iccVar.r;
        this.t = iccVar.t;
        this.u = iccVar.u;
        this.v = iccVar.v;
        this.w = iccVar.w;
        this.x = iccVar.x;
        this.y = iccVar.y;
        this.z = iccVar.A;
        this.A = iccVar.B;
        this.B = iccVar.z;
        this.C = iccVar.C;
        this.D = iccVar.D;
        this.E = iccVar.E;
        this.F = iccVar.F;
        this.G = iccVar.G;
        this.I = new HashSet(iccVar.I);
        this.H = new HashMap(iccVar.H);
    }
}
