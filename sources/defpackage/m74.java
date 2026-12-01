package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
public final class m74 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public final boolean C;
    public final boolean D;
    public final Context a;
    public final xlb b;
    public okb c;
    public final okb d;
    public okb e;
    public okb f;
    public final l00 g;
    public final b41 h;
    public Looper i;
    public final int j;
    public final a00 k;
    public final boolean l;
    public final boolean m;
    public final u3a n;
    public final yz9 o;
    public final short p;
    public final short q;
    public final short r;
    public final id3 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        short s;
        String str = jhc.a;
        String c = gxd.c(Build.DEVICE);
        if (!c.contains("emulator") && !c.contains("emu64a") && !c.contains("emu64x") && !c.contains("generic") && !c.contains("vsoc")) {
            s = 10000;
        } else {
            s = 30000;
        }
        E = s;
        F = true;
    }

    public m74(Context context, okb okbVar, okb okbVar2) {
        short s;
        l00 l00Var = new l00(context, (byte) 4);
        v40 v40Var = new v40((byte) 3);
        l00 l00Var2 = new l00(context, (byte) 5);
        b41 b41Var = new b41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = okbVar;
        this.d = okbVar2;
        this.e = l00Var;
        this.f = v40Var;
        this.g = l00Var2;
        this.h = b41Var;
        this.i = jhc.z();
        this.k = a00.i;
        this.l = true;
        this.m = true;
        this.n = u3a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = yz9.b;
        this.s = new id3(jhc.T(20L), jhc.T(500L));
        this.b = xlb.a;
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
        new tk2();
        this.C = true;
        this.D = true;
    }

    public final z74 a() {
        x1f.p(!this.A);
        this.A = true;
        return new z74(this);
    }

    public final void b(kd3 kd3Var) {
        x1f.p(!this.A);
        this.f = new nd3(kd3Var, (byte) 1);
    }

    public m74(Context context) {
        this(context, new l00(context, (byte) 2), new l00(context, (byte) 3));
    }
}
