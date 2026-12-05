package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class g84 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final eob b;
    public vmb c;
    public final vmb d;
    public vmb e;
    public vmb f;
    public final z00 g;
    public final o41 h;
    public Looper i;
    public final int j;
    public final o00 k;
    public final boolean l;
    public final boolean m;
    public final t5a n;
    public final w1a o;
    public final short p;
    public final short q;
    public final short r;
    public final be3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = wjc.a;
        String c = wzd.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public g84(Context context, vmb vmbVar, vmb vmbVar2) {
        short s;
        z00 z00Var = new z00(context, (byte) 4);
        j50 j50Var = new j50((byte) 3);
        z00 z00Var2 = new z00(context, (byte) 5);
        o41 o41Var = new o41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = vmbVar;
        this.d = vmbVar2;
        this.e = z00Var;
        this.f = j50Var;
        this.g = z00Var2;
        this.h = o41Var;
        this.i = wjc.z();
        this.k = o00.i;
        this.l = true;
        this.m = true;
        this.n = t5a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = w1a.b;
        this.s = new be3(wjc.T(20L), wjc.T(500L));
        this.b = eob.a;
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
        new gl2();
        this.C = true;
        this.D = true;
    }

    public final t84 a() {
        q4f.p(!this.A);
        this.A = true;
        return new t84(this);
    }

    public final void b(de3 de3Var) {
        q4f.p(!this.A);
        this.f = new ge3(de3Var, (byte) 1);
    }

    public g84(Context context) {
        this(context, new z00(context, (byte) 2), new z00(context, (byte) 3));
    }
}
