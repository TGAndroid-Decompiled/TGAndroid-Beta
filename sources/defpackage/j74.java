package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class j74 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public final boolean C;
    public final boolean D;
    public final Context a;
    public final vjb b;
    public mib c;
    public final mib d;
    public mib e;
    public mib f;
    public final a10 g;
    public final p41 h;
    public Looper i;
    public final int j;
    public final o00 k;
    public final boolean l;
    public final boolean m;
    public final t1a n;
    public final xx9 o;
    public final short p;
    public final short q;
    public final short r;
    public final kd3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = ifc.a;
        String c = wud.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public j74(Context context, mib mibVar, mib mibVar2) {
        short s;
        a10 a10Var = new a10(context, (byte) 4);
        l50 l50Var = new l50((byte) 3);
        a10 a10Var2 = new a10(context, (byte) 5);
        p41 p41Var = new p41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = mibVar;
        this.d = mibVar2;
        this.e = a10Var;
        this.f = l50Var;
        this.g = a10Var2;
        this.h = p41Var;
        this.i = ifc.z();
        this.k = o00.i;
        this.l = true;
        this.m = true;
        this.n = t1a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = xx9.b;
        this.s = new kd3(ifc.T(20L), ifc.T(500L));
        this.b = vjb.a;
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
        new yk2();
        this.C = true;
        this.D = true;
    }

    public final v74 a() {
        kze.p(!this.A);
        this.A = true;
        return new v74(this);
    }

    public final void b(md3 md3Var) {
        kze.p(!this.A);
        this.f = new pd3(md3Var, (byte) 1);
    }

    public j74(Context context) {
        this(context, new a10(context, (byte) 2), new a10(context, (byte) 3));
    }
}
