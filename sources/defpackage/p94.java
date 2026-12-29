package defpackage;

import android.content.Context;
import android.os.Looper;
public final class p94 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final irb b;
    public ypb c;
    public ypb d;
    public ypb e;
    public ypb f;
    public final x10 g;
    public final h51 h;
    public Looper i;
    public final int j;
    public final n10 k;
    public final boolean l;
    public final boolean m;
    public final c9a n;
    public final e5a o;
    public final short p;
    public final short q;
    public final short r;
    public final ue3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        short s;
        if (lbf.S()) {
            s = 30000;
        } else {
            s = 10000;
        }
        E = s;
        F = true;
    }

    public p94(Context context, ypb ypbVar, ypb ypbVar2) {
        short s;
        x10 x10Var = new x10(context, (byte) 4);
        o60 o60Var = new o60((byte) 3);
        x10 x10Var2 = new x10(context, (byte) 5);
        h51 h51Var = new h51((byte) 6);
        context.getClass();
        this.a = context;
        this.c = ypbVar;
        this.d = ypbVar2;
        this.e = x10Var;
        this.f = o60Var;
        this.g = x10Var2;
        this.h = h51Var;
        this.i = lbf.B();
        this.k = n10.i;
        this.l = true;
        this.m = true;
        this.n = c9a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = e5a.b;
        this.s = new ue3(lbf.X(20L), lbf.X(500L));
        this.b = irb.a;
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
        new ll2();
        this.C = true;
        this.D = true;
    }

    public final fa4 a() {
        wyh.q(!this.A);
        this.A = true;
        return new fa4(this);
    }

    public final void b() {
        wyh.q(!this.A);
        this.C = false;
    }

    public final void c(we3 we3Var) {
        wyh.q(!this.A);
        we3Var.getClass();
        this.f = new ze3(we3Var, (byte) 1);
    }

    public final void d(hg3 hg3Var) {
        wyh.q(!this.A);
        hg3Var.getClass();
        this.e = new ze3(hg3Var, (byte) 3);
    }

    public p94(Context context, pk9 pk9Var) {
        this(context, new ze3(pk9Var, (byte) 5), new x10(context, (byte) 1));
    }

    public p94(Context context) {
        this(context, new x10(context, (byte) 2), new x10(context, (byte) 3));
    }
}
