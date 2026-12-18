package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class vkc {
    public boolean A;
    public hp9 B;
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
    public hp9 m;
    public hp9 n;
    public hp9 o;
    public int p;
    public hp9 q;
    public hp9 r;
    public int s;
    public int t;
    public int u;
    public hp9 v;
    public ukc w;
    public boolean x;
    public hp9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public vkc() {
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        this.m = hp9Var;
        this.n = hp9Var;
        this.o = hp9Var;
        this.p = 0;
        this.q = hp9Var;
        this.r = hp9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = hp9Var;
        this.w = ukc.d;
        this.x = false;
        this.y = hp9Var;
        this.z = 0;
        this.A = true;
        this.B = hp9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static hp9 e(String[] strArr) {
        sz5 p = uz5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(ovc.Y(str));
        }
        return p.g();
    }

    public void a(tkc tkcVar) {
        this.H.put(tkcVar.a, tkcVar);
    }

    public wkc b() {
        return new wkc(this);
    }

    public vkc c() {
        this.H.clear();
        return this;
    }

    public final void d(wkc wkcVar) {
        this.a = wkcVar.a;
        this.b = wkcVar.b;
        this.c = wkcVar.c;
        this.d = wkcVar.d;
        this.e = wkcVar.e;
        this.f = wkcVar.f;
        this.g = wkcVar.g;
        this.h = wkcVar.h;
        this.i = wkcVar.i;
        this.j = wkcVar.j;
        this.k = wkcVar.k;
        this.l = wkcVar.l;
        this.n = wkcVar.n;
        this.m = wkcVar.m;
        this.o = wkcVar.o;
        this.p = wkcVar.p;
        this.q = wkcVar.q;
        this.s = wkcVar.s;
        this.r = wkcVar.r;
        this.t = wkcVar.t;
        this.u = wkcVar.u;
        this.v = wkcVar.v;
        this.w = wkcVar.w;
        this.x = wkcVar.x;
        this.y = wkcVar.y;
        this.z = wkcVar.A;
        this.A = wkcVar.B;
        this.B = wkcVar.z;
        this.C = wkcVar.C;
        this.D = wkcVar.D;
        this.E = wkcVar.E;
        this.F = wkcVar.F;
        this.G = wkcVar.G;
        this.I = new HashSet(wkcVar.I);
        this.H = new HashMap(wkcVar.H);
    }
}
