package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class b94 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final itb b;
    public zrb c;
    public final zrb d;
    public zrb e;
    public zrb f;
    public final j10 g;
    public final v41 h;
    public Looper i;
    public final int j;
    public final z00 k;
    public final boolean l;
    public final boolean m;
    public final w9a n;
    public final z5a o;
    public final short p;
    public final short q;
    public final short r;
    public final te3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = spc.a;
        String c = b6e.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public b94(Context context, zrb zrbVar, zrb zrbVar2) {
        short s;
        j10 j10Var = new j10(context, (byte) 4);
        u50 u50Var = new u50((byte) 3);
        j10 j10Var2 = new j10(context, (byte) 5);
        v41 v41Var = new v41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = zrbVar;
        this.d = zrbVar2;
        this.e = j10Var;
        this.f = u50Var;
        this.g = j10Var2;
        this.h = v41Var;
        this.i = spc.z();
        this.k = z00.i;
        this.l = true;
        this.m = true;
        this.n = w9a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = z5a.b;
        this.s = new te3(spc.T(20L), spc.T(500L));
        this.b = itb.a;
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

    public final o94 a() {
        uaf.p(!this.A);
        this.A = true;
        return new o94(this);
    }

    public final void b(we3 we3Var) {
        uaf.p(!this.A);
        this.f = new ze3(we3Var, (byte) 1);
    }

    public b94(Context context) {
        this(context, new j10(context, (byte) 2), new j10(context, (byte) 3));
    }
}
