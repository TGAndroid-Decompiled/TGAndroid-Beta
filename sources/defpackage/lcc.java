package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class lcc {
    public boolean A;
    public li9 B;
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
    public li9 m;
    public li9 n;
    public li9 o;
    public int p;
    public li9 q;
    public li9 r;
    public int s;
    public int t;
    public int u;
    public li9 v;
    public kcc w;
    public boolean x;
    public li9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public lcc() {
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.m = li9Var;
        this.n = li9Var;
        this.o = li9Var;
        this.p = 0;
        this.q = li9Var;
        this.r = li9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = li9Var;
        this.w = kcc.d;
        this.x = false;
        this.y = li9Var;
        this.z = 0;
        this.A = true;
        this.B = li9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static li9 e(String[] strArr) {
        yu5 p = bv5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(smc.U(str));
        }
        return p.f();
    }

    public void a(jcc jccVar) {
        this.H.put(jccVar.a, jccVar);
    }

    public mcc b() {
        return new mcc(this);
    }

    public lcc c() {
        this.H.clear();
        return this;
    }

    public final void d(mcc mccVar) {
        this.a = mccVar.a;
        this.b = mccVar.b;
        this.c = mccVar.c;
        this.d = mccVar.d;
        this.e = mccVar.e;
        this.f = mccVar.f;
        this.g = mccVar.g;
        this.h = mccVar.h;
        this.i = mccVar.i;
        this.j = mccVar.j;
        this.k = mccVar.k;
        this.l = mccVar.l;
        this.n = mccVar.n;
        this.m = mccVar.m;
        this.o = mccVar.o;
        this.p = mccVar.p;
        this.q = mccVar.q;
        this.s = mccVar.s;
        this.r = mccVar.r;
        this.t = mccVar.t;
        this.u = mccVar.u;
        this.v = mccVar.v;
        this.w = mccVar.w;
        this.x = mccVar.x;
        this.y = mccVar.y;
        this.z = mccVar.A;
        this.A = mccVar.B;
        this.B = mccVar.z;
        this.C = mccVar.C;
        this.D = mccVar.D;
        this.E = mccVar.E;
        this.F = mccVar.F;
        this.G = mccVar.G;
        this.I = new HashSet(mccVar.I);
        this.H = new HashMap(mccVar.H);
    }
}
