package defpackage;

import android.content.Context;
import android.os.Looper;
public final class o94 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final apb b;
    public qnb c;
    public qnb d;
    public qnb e;
    public qnb f;
    public final x10 g;
    public final g51 h;
    public Looper i;
    public final int j;
    public final n10 k;
    public final boolean l;
    public final boolean m;
    public final g7a n;
    public final j3a o;
    public final short p;
    public final short q;
    public final short r;
    public final te3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        short s;
        if (t7f.S()) {
            s = 30000;
        } else {
            s = 10000;
        }
        E = s;
        F = true;
    }

    public o94(Context context, qnb qnbVar, qnb qnbVar2) {
        short s;
        x10 x10Var = new x10(context, (byte) 4);
        o60 o60Var = new o60((byte) 3);
        x10 x10Var2 = new x10(context, (byte) 5);
        g51 g51Var = new g51((byte) 6);
        context.getClass();
        this.a = context;
        this.c = qnbVar;
        this.d = qnbVar2;
        this.e = x10Var;
        this.f = o60Var;
        this.g = x10Var2;
        this.h = g51Var;
        this.i = t7f.B();
        this.k = n10.i;
        this.l = true;
        this.m = true;
        this.n = g7a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = j3a.b;
        this.s = new te3(t7f.X(20L), t7f.X(500L));
        this.b = apb.a;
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
        new kl2();
        this.C = true;
        this.D = true;
    }

    public final ea4 a() {
        evh.q(!this.A);
        this.A = true;
        return new ea4(this);
    }

    public final void b() {
        evh.q(!this.A);
        this.C = false;
    }

    public final void c(ve3 ve3Var) {
        evh.q(!this.A);
        ve3Var.getClass();
        this.f = new ye3(ve3Var, (byte) 1);
    }

    public final void d(gg3 gg3Var) {
        evh.q(!this.A);
        gg3Var.getClass();
        this.e = new ye3(gg3Var, (byte) 3);
    }

    public o94(Context context, xi9 xi9Var) {
        this(context, new ye3(xi9Var, (byte) 5), new x10(context, (byte) 1));
    }

    public o94(Context context) {
        this(context, new x10(context, (byte) 2), new x10(context, (byte) 3));
    }
}
