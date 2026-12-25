package defpackage;

import java.util.HashMap;
import java.util.HashSet;
public class plc {
    public boolean A;
    public zp9 B;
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
    public zp9 m;
    public zp9 n;
    public zp9 o;
    public int p;
    public zp9 q;
    public zp9 r;
    public int s;
    public int t;
    public int u;
    public zp9 v;
    public olc w;
    public boolean x;
    public zp9 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public plc() {
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.m = zp9Var;
        this.n = zp9Var;
        this.o = zp9Var;
        this.p = 0;
        this.q = zp9Var;
        this.r = zp9Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = zp9Var;
        this.w = olc.d;
        this.x = false;
        this.y = zp9Var;
        this.z = 0;
        this.A = true;
        this.B = zp9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static zp9 e(String[] strArr) {
        v06 p = x06.p();
        for (String str : strArr) {
            str.getClass();
            p.c(swc.Y(str));
        }
        return p.g();
    }

    public void a(nlc nlcVar) {
        this.H.put(nlcVar.a, nlcVar);
    }

    public qlc b() {
        return new qlc(this);
    }

    public plc c() {
        this.H.clear();
        return this;
    }

    public final void d(qlc qlcVar) {
        this.a = qlcVar.a;
        this.b = qlcVar.b;
        this.c = qlcVar.c;
        this.d = qlcVar.d;
        this.e = qlcVar.e;
        this.f = qlcVar.f;
        this.g = qlcVar.g;
        this.h = qlcVar.h;
        this.i = qlcVar.i;
        this.j = qlcVar.j;
        this.k = qlcVar.k;
        this.l = qlcVar.l;
        this.n = qlcVar.n;
        this.m = qlcVar.m;
        this.o = qlcVar.o;
        this.p = qlcVar.p;
        this.q = qlcVar.q;
        this.s = qlcVar.s;
        this.r = qlcVar.r;
        this.t = qlcVar.t;
        this.u = qlcVar.u;
        this.v = qlcVar.v;
        this.w = qlcVar.w;
        this.x = qlcVar.x;
        this.y = qlcVar.y;
        this.z = qlcVar.A;
        this.A = qlcVar.B;
        this.B = qlcVar.z;
        this.C = qlcVar.C;
        this.D = qlcVar.D;
        this.E = qlcVar.E;
        this.F = qlcVar.F;
        this.G = qlcVar.G;
        this.I = new HashSet(qlcVar.I);
        this.H = new HashMap(qlcVar.H);
    }
}
