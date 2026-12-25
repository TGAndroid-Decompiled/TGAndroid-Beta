package defpackage;

import android.content.Context;
import android.os.Looper;
public final class id4 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final yzb b;
    public oyb c;
    public oyb d;
    public oyb e;
    public oyb f;
    public final o20 g;
    public final n61 h;
    public Looper i;
    public final int j;
    public final e20 k;
    public final boolean l;
    public final boolean m;
    public final jga n;
    public final jca o;
    public final short p;
    public final short q;
    public final short r;
    public final uh3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        short s;
        if (swc.S()) {
            s = 30000;
        } else {
            s = 10000;
        }
        E = s;
        F = true;
    }

    public id4(Context context, oyb oybVar, oyb oybVar2) {
        short s;
        o20 o20Var = new o20(context, (byte) 4);
        f70 f70Var = new f70((byte) 3);
        o20 o20Var2 = new o20(context, (byte) 5);
        n61 n61Var = new n61((byte) 6);
        context.getClass();
        this.a = context;
        this.c = oybVar;
        this.d = oybVar2;
        this.e = o20Var;
        this.f = f70Var;
        this.g = o20Var2;
        this.h = n61Var;
        this.i = swc.B();
        this.k = e20.i;
        this.l = true;
        this.m = true;
        this.n = jga.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = jca.b;
        this.s = new uh3(swc.X(20L), swc.X(500L));
        this.b = yzb.a;
        this.t = (short) 500;
        this.u = (short) 2000;
        this.v = 600000;
        boolean z = F;
        if (z) {
            s = E;
        } else {
            s = 2147483647;
        }
        this.w = s;
        this.x = z ? 60000 : Integer.MAX_VALUE;
        this.y = 600000;
        this.z = true;
        this.B = "";
        this.j = -1000;
        new h5g();
        this.C = true;
        this.D = true;
    }

    public final yd4 a() {
        tjf.q(!this.A);
        this.A = true;
        return new yd4(this);
    }

    public final void b() {
        tjf.q(!this.A);
        this.C = false;
    }

    public final void c(wh3 wh3Var) {
        tjf.q(!this.A);
        wh3Var.getClass();
        this.f = new zh3(wh3Var, (byte) 1);
    }

    public final void d(ij3 ij3Var) {
        tjf.q(!this.A);
        ij3Var.getClass();
        this.e = new zh3(ij3Var, (byte) 3);
    }

    public id4(Context context, ir9 ir9Var) {
        this(context, new zh3(ir9Var, (byte) 5), new o20(context, (byte) 1));
    }

    public id4(Context context) {
        this(context, new o20(context, (byte) 2), new o20(context, (byte) 3));
    }
}
