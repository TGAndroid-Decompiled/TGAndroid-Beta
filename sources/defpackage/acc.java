package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class acc {
    public boolean A;
    public fi9 B;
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
    public fi9 m;
    public fi9 n;
    public fi9 o;
    public int p;
    public fi9 q;
    public fi9 r;
    public int s;
    public int t;
    public int u;
    public fi9 v;
    public zbc w;
    public boolean x;
    public fi9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public acc() {
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        this.m = fi9Var;
        this.n = fi9Var;
        this.o = fi9Var;
        this.p = 0;
        this.q = fi9Var;
        this.r = fi9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = fi9Var;
        this.w = zbc.d;
        this.x = false;
        this.y = fi9Var;
        this.z = 0;
        this.A = true;
        this.B = fi9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static fi9 e(String[] strArr) {
        tu5 p = wu5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(gmc.U(str));
        }
        return p.f();
    }

    public void a(ybc ybcVar) {
        this.H.put(ybcVar.a, ybcVar);
    }

    public bcc b() {
        return new bcc(this);
    }

    public acc c() {
        this.H.clear();
        return this;
    }

    public final void d(bcc bccVar) {
        this.a = bccVar.a;
        this.b = bccVar.b;
        this.c = bccVar.c;
        this.d = bccVar.d;
        this.e = bccVar.e;
        this.f = bccVar.f;
        this.g = bccVar.g;
        this.h = bccVar.h;
        this.i = bccVar.i;
        this.j = bccVar.j;
        this.k = bccVar.k;
        this.l = bccVar.l;
        this.n = bccVar.n;
        this.m = bccVar.m;
        this.o = bccVar.o;
        this.p = bccVar.p;
        this.q = bccVar.q;
        this.s = bccVar.s;
        this.r = bccVar.r;
        this.t = bccVar.t;
        this.u = bccVar.u;
        this.v = bccVar.v;
        this.w = bccVar.w;
        this.x = bccVar.x;
        this.y = bccVar.y;
        this.z = bccVar.A;
        this.A = bccVar.B;
        this.B = bccVar.z;
        this.C = bccVar.C;
        this.D = bccVar.D;
        this.E = bccVar.E;
        this.F = bccVar.F;
        this.G = bccVar.G;
        this.I = new HashSet(bccVar.I);
        this.H = new HashMap(bccVar.H);
    }
}
