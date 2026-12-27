package defpackage;

import android.content.Context;
import android.os.Looper;
public final class dd4 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final y0c b;
    public ozb c;
    public ozb d;
    public ozb e;
    public ozb f;
    public final m20 g;
    public final j61 h;
    public Looper i;
    public final int j;
    public final c20 k;
    public final boolean l;
    public final boolean m;
    public final bha n;
    public final bda o;
    public final short p;
    public final short q;
    public final short r;
    public final oh3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        short s;
        if (ghe.S()) {
            s = 30000;
        } else {
            s = 10000;
        }
        E = s;
        F = true;
    }

    public dd4(Context context, ozb ozbVar, ozb ozbVar2) {
        short s;
        m20 m20Var = new m20(context, (byte) 4);
        d70 d70Var = new d70((byte) 3);
        m20 m20Var2 = new m20(context, (byte) 5);
        j61 j61Var = new j61((byte) 6);
        context.getClass();
        this.a = context;
        this.c = ozbVar;
        this.d = ozbVar2;
        this.e = m20Var;
        this.f = d70Var;
        this.g = m20Var2;
        this.h = j61Var;
        this.i = ghe.B();
        this.k = c20.i;
        this.l = true;
        this.m = true;
        this.n = bha.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = bda.b;
        this.s = new oh3(ghe.X(20L), ghe.X(500L));
        this.b = y0c.a;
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
        new wph();
        this.C = true;
        this.D = true;
    }

    public final td4 a() {
        i4h.q(!this.A);
        this.A = true;
        return new td4(this);
    }

    public final void b() {
        i4h.q(!this.A);
        this.C = false;
    }

    public final void c(qh3 qh3Var) {
        i4h.q(!this.A);
        qh3Var.getClass();
        this.f = new th3(qh3Var, (byte) 1);
    }

    public final void d(bj3 bj3Var) {
        i4h.q(!this.A);
        bj3Var.getClass();
        this.e = new th3(bj3Var, (byte) 3);
    }

    public dd4(Context context, cs9 cs9Var) {
        this(context, new th3(cs9Var, (byte) 5), new m20(context, (byte) 1));
    }

    public dd4(Context context) {
        this(context, new m20(context, (byte) 2), new m20(context, (byte) 3));
    }
}
