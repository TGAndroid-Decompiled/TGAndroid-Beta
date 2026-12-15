package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class d94 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final wqb b;
    public npb c;
    public final npb d;
    public npb e;
    public npb f;
    public final j10 g;
    public final y41 h;
    public Looper i;
    public final int j;
    public final y00 k;
    public final boolean l;
    public final boolean m;
    public final y7a n;
    public final c4a o;
    public final short p;
    public final short q;
    public final short r;
    public final ye3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = nmc.a;
        String c = p2e.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public d94(Context context, npb npbVar, npb npbVar2) {
        short s;
        j10 j10Var = new j10(context, (byte) 4);
        u50 u50Var = new u50((byte) 3);
        j10 j10Var2 = new j10(context, (byte) 5);
        y41 y41Var = new y41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = npbVar;
        this.d = npbVar2;
        this.e = j10Var;
        this.f = u50Var;
        this.g = j10Var2;
        this.h = y41Var;
        this.i = nmc.z();
        this.k = y00.i;
        this.l = true;
        this.m = true;
        this.n = y7a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = c4a.b;
        this.s = new ye3(nmc.T(20L), nmc.T(500L));
        this.b = wqb.a;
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
        new bm2();
        this.C = true;
        this.D = true;
    }

    public final q94 a() {
        k7f.p(!this.A);
        this.A = true;
        return new q94(this);
    }

    public final void b(af3 af3Var) {
        k7f.p(!this.A);
        this.f = new df3(af3Var, (byte) 1);
    }

    public d94(Context context) {
        this(context, new j10(context, (byte) 2), new j10(context, (byte) 3));
    }
}
