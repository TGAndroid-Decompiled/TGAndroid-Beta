package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class afc {
    public boolean A;
    public gk9 B;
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
    public gk9 m;
    public gk9 n;
    public gk9 o;
    public int p;
    public gk9 q;
    public gk9 r;
    public int s;
    public int t;
    public int u;
    public gk9 v;
    public zec w;
    public boolean x;
    public gk9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public afc() {
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        this.m = gk9Var;
        this.n = gk9Var;
        this.o = gk9Var;
        this.p = 0;
        this.q = gk9Var;
        this.r = gk9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = gk9Var;
        this.w = zec.d;
        this.x = false;
        this.y = gk9Var;
        this.z = 0;
        this.A = true;
        this.B = gk9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static gk9 e(String[] strArr) {
        iv5 p = lv5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(spc.U(str));
        }
        return p.f();
    }

    public void a(yec yecVar) {
        this.H.put(yecVar.a, yecVar);
    }

    public bfc b() {
        return new bfc(this);
    }

    public afc c() {
        this.H.clear();
        return this;
    }

    public final void d(bfc bfcVar) {
        this.a = bfcVar.a;
        this.b = bfcVar.b;
        this.c = bfcVar.c;
        this.d = bfcVar.d;
        this.e = bfcVar.e;
        this.f = bfcVar.f;
        this.g = bfcVar.g;
        this.h = bfcVar.h;
        this.i = bfcVar.i;
        this.j = bfcVar.j;
        this.k = bfcVar.k;
        this.l = bfcVar.l;
        this.n = bfcVar.n;
        this.m = bfcVar.m;
        this.o = bfcVar.o;
        this.p = bfcVar.p;
        this.q = bfcVar.q;
        this.s = bfcVar.s;
        this.r = bfcVar.r;
        this.t = bfcVar.t;
        this.u = bfcVar.u;
        this.v = bfcVar.v;
        this.w = bfcVar.w;
        this.x = bfcVar.x;
        this.y = bfcVar.y;
        this.z = bfcVar.A;
        this.A = bfcVar.B;
        this.B = bfcVar.z;
        this.C = bfcVar.C;
        this.D = bfcVar.D;
        this.E = bfcVar.E;
        this.F = bfcVar.F;
        this.G = bfcVar.G;
        this.I = new HashSet(bfcVar.I);
        this.H = new HashMap(bfcVar.H);
    }
}
