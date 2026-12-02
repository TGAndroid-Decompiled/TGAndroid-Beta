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
    public final rmb b;
    public ilb c;
    public final ilb d;
    public ilb e;
    public ilb f;
    public final y00 g;
    public final n41 h;
    public Looper i;
    public final int j;
    public final n00 k;
    public final boolean l;
    public final boolean m;
    public final l4a n;
    public final p0a o;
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
        String str = hic.a;
        String c = hyd.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public g84(Context context, ilb ilbVar, ilb ilbVar2) {
        short s;
        y00 y00Var = new y00(context, (byte) 4);
        i50 i50Var = new i50((byte) 3);
        y00 y00Var2 = new y00(context, (byte) 5);
        n41 n41Var = new n41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = ilbVar;
        this.d = ilbVar2;
        this.e = y00Var;
        this.f = i50Var;
        this.g = y00Var2;
        this.h = n41Var;
        this.i = hic.z();
        this.k = n00.i;
        this.l = true;
        this.m = true;
        this.n = l4a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = p0a.b;
        this.s = new be3(hic.T(20L), hic.T(500L));
        this.b = rmb.a;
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
        w2f.p(!this.A);
        this.A = true;
        return new t84(this);
    }

    public final void b(de3 de3Var) {
        w2f.p(!this.A);
        this.f = new ge3(de3Var, (byte) 1);
    }

    public g84(Context context) {
        this(context, new y00(context, (byte) 2), new y00(context, (byte) 3));
    }
}
