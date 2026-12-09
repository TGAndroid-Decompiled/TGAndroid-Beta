package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class o84 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final ipb b;
    public znb c;
    public final znb d;
    public znb e;
    public znb f;
    public final j10 g;
    public final y41 h;
    public Looper i;
    public final int j;
    public final y00 k;
    public final boolean l;
    public final boolean m;
    public final x6a n;
    public final c3a o;
    public final short p;
    public final short q;
    public final short r;
    public final me3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = wkc.a;
        String c = t0e.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public o84(Context context, znb znbVar, znb znbVar2) {
        short s;
        j10 j10Var = new j10(context, (byte) 4);
        t50 t50Var = new t50((byte) 3);
        j10 j10Var2 = new j10(context, (byte) 5);
        y41 y41Var = new y41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = znbVar;
        this.d = znbVar2;
        this.e = j10Var;
        this.f = t50Var;
        this.g = j10Var2;
        this.h = y41Var;
        this.i = wkc.z();
        this.k = y00.i;
        this.l = true;
        this.m = true;
        this.n = x6a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = c3a.b;
        this.s = new me3(wkc.T(20L), wkc.T(500L));
        this.b = ipb.a;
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
        new pl2();
        this.C = true;
        this.D = true;
    }

    public final b94 a() {
        p5f.p(!this.A);
        this.A = true;
        return new b94(this);
    }

    public final void b(oe3 oe3Var) {
        p5f.p(!this.A);
        this.f = new re3(oe3Var, (byte) 1);
    }

    public o84(Context context) {
        this(context, new j10(context, (byte) 2), new j10(context, (byte) 3));
    }
}
