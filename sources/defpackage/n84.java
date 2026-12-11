package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class n84 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final epb b;
    public vnb c;
    public final vnb d;
    public vnb e;
    public vnb f;
    public final i10 g;
    public final y41 h;
    public Looper i;
    public final int j;
    public final x00 k;
    public final boolean l;
    public final boolean m;
    public final r6a n;
    public final t2a o;
    public final short p;
    public final short q;
    public final short r;
    public final ke3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = nkc.a;
        String c = m0e.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public n84(Context context, vnb vnbVar, vnb vnbVar2) {
        short s;
        i10 i10Var = new i10(context, (byte) 4);
        t50 t50Var = new t50((byte) 3);
        i10 i10Var2 = new i10(context, (byte) 5);
        y41 y41Var = new y41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = vnbVar;
        this.d = vnbVar2;
        this.e = i10Var;
        this.f = t50Var;
        this.g = i10Var2;
        this.h = y41Var;
        this.i = nkc.z();
        this.k = x00.i;
        this.l = true;
        this.m = true;
        this.n = r6a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = t2a.b;
        this.s = new ke3(nkc.T(20L), nkc.T(500L));
        this.b = epb.a;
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

    public final a94 a() {
        g5f.p(!this.A);
        this.A = true;
        return new a94(this);
    }

    public final void b(me3 me3Var) {
        g5f.p(!this.A);
        this.f = new pe3(me3Var, (byte) 1);
    }

    public n84(Context context) {
        this(context, new i10(context, (byte) 2), new i10(context, (byte) 3));
    }
}
