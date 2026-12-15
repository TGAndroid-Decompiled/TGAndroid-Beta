package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class jcc {
    public boolean A;
    public ji9 B;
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
    public ji9 m;
    public ji9 n;
    public ji9 o;
    public int p;
    public ji9 q;
    public ji9 r;
    public int s;
    public int t;
    public int u;
    public ji9 v;
    public icc w;
    public boolean x;
    public ji9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public jcc() {
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        this.m = ji9Var;
        this.n = ji9Var;
        this.o = ji9Var;
        this.p = 0;
        this.q = ji9Var;
        this.r = ji9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = ji9Var;
        this.w = icc.d;
        this.x = false;
        this.y = ji9Var;
        this.z = 0;
        this.A = true;
        this.B = ji9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static ji9 e(String[] strArr) {
        wu5 p = zu5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(pmc.U(str));
        }
        return p.f();
    }

    public void a(hcc hccVar) {
        this.H.put(hccVar.a, hccVar);
    }

    public kcc b() {
        return new kcc(this);
    }

    public jcc c() {
        this.H.clear();
        return this;
    }

    public final void d(kcc kccVar) {
        this.a = kccVar.a;
        this.b = kccVar.b;
        this.c = kccVar.c;
        this.d = kccVar.d;
        this.e = kccVar.e;
        this.f = kccVar.f;
        this.g = kccVar.g;
        this.h = kccVar.h;
        this.i = kccVar.i;
        this.j = kccVar.j;
        this.k = kccVar.k;
        this.l = kccVar.l;
        this.n = kccVar.n;
        this.m = kccVar.m;
        this.o = kccVar.o;
        this.p = kccVar.p;
        this.q = kccVar.q;
        this.s = kccVar.s;
        this.r = kccVar.r;
        this.t = kccVar.t;
        this.u = kccVar.u;
        this.v = kccVar.v;
        this.w = kccVar.w;
        this.x = kccVar.x;
        this.y = kccVar.y;
        this.z = kccVar.A;
        this.A = kccVar.B;
        this.B = kccVar.z;
        this.C = kccVar.C;
        this.D = kccVar.D;
        this.E = kccVar.E;
        this.F = kccVar.F;
        this.G = kccVar.G;
        this.I = new HashSet(kccVar.I);
        this.H = new HashMap(kccVar.H);
    }
}
