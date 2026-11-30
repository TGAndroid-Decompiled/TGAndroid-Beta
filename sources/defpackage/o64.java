package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class o64 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public final boolean C;
    public final boolean D;
    public final Context a;
    public final ljb b;
    public cib c;
    public final cib d;
    public cib e;
    public cib f;
    public final a00 g;
    public final q31 h;
    public Looper i;
    public final int j;
    public final nz k;
    public final boolean l;
    public final boolean m;
    public final l1a n;
    public final px9 o;
    public final short p;
    public final short q;
    public final short r;
    public final lc3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = xec.a;
        String c = gud.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public o64(Context context, cib cibVar, cib cibVar2) {
        short s;
        a00 a00Var = new a00(context, (byte) 4);
        l40 l40Var = new l40((byte) 3);
        a00 a00Var2 = new a00(context, (byte) 5);
        q31 q31Var = new q31((byte) 6);
        context.getClass();
        this.a = context;
        this.c = cibVar;
        this.d = cibVar2;
        this.e = a00Var;
        this.f = l40Var;
        this.g = a00Var2;
        this.h = q31Var;
        this.i = xec.z();
        this.k = nz.i;
        this.l = true;
        this.m = true;
        this.n = l1a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = px9.b;
        this.s = new lc3(xec.T(20L), xec.T(500L));
        this.b = ljb.a;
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
        new zj2();
        this.C = true;
        this.D = true;
    }

    public final b74 a() {
        yye.p(!this.A);
        this.A = true;
        return new b74(this);
    }

    public final void b(nc3 nc3Var) {
        yye.p(!this.A);
        this.f = new qc3(nc3Var, (byte) 1);
    }

    public o64(Context context) {
        this(context, new a00(context, (byte) 2), new a00(context, (byte) 3));
    }
}
