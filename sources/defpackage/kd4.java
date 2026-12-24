package defpackage;

import android.content.Context;
import android.os.Looper;
public final class kd4 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final f1c b;
    public vzb c;
    public vzb d;
    public vzb e;
    public vzb f;
    public final o20 g;
    public final p61 h;
    public Looper i;
    public final int j;
    public final e20 k;
    public final boolean l;
    public final boolean m;
    public final jha n;
    public final jda o;
    public final short p;
    public final short q;
    public final short r;
    public final wh3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        short s;
        if (ayc.S()) {
            s = 30000;
        } else {
            s = 10000;
        }
        E = s;
        F = true;
    }

    public kd4(Context context, vzb vzbVar, vzb vzbVar2) {
        short s;
        o20 o20Var = new o20(context, (byte) 4);
        f70 f70Var = new f70((byte) 3);
        o20 o20Var2 = new o20(context, (byte) 5);
        p61 p61Var = new p61((byte) 6);
        context.getClass();
        this.a = context;
        this.c = vzbVar;
        this.d = vzbVar2;
        this.e = o20Var;
        this.f = f70Var;
        this.g = o20Var2;
        this.h = p61Var;
        this.i = ayc.B();
        this.k = e20.i;
        this.l = true;
        this.m = true;
        this.n = jha.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = jda.b;
        this.s = new wh3(ayc.X(20L), ayc.X(500L));
        this.b = f1c.a;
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
        new q6g();
        this.C = true;
        this.D = true;
    }

    public final ae4 a() {
        alf.q(!this.A);
        this.A = true;
        return new ae4(this);
    }

    public final void b() {
        alf.q(!this.A);
        this.C = false;
    }

    public final void c(yh3 yh3Var) {
        alf.q(!this.A);
        yh3Var.getClass();
        this.f = new bi3(yh3Var, (byte) 1);
    }

    public final void d(kj3 kj3Var) {
        alf.q(!this.A);
        kj3Var.getClass();
        this.e = new bi3(kj3Var, (byte) 3);
    }

    public kd4(Context context, is9 is9Var) {
        this(context, new bi3(is9Var, (byte) 5), new o20(context, (byte) 1));
    }

    public kd4(Context context) {
        this(context, new o20(context, (byte) 2), new o20(context, (byte) 3));
    }
}
