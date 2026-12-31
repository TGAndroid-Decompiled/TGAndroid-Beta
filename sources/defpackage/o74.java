package defpackage;

import android.content.Context;
import android.os.Looper;
public final class o74 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final xjb b;
    public nib c;
    public nib d;
    public nib e;
    public nib f;
    public final s10 g;
    public final v41 h;
    public Looper i;
    public final int j;
    public final i10 k;
    public final boolean l;
    public final boolean m;
    public final b3a n;
    public final gz9 o;
    public final short p;
    public final short q;
    public final short r;
    public final dd3 s;
    public final short t;
    public final short u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        short s;
        if (pjf.S()) {
            s = 30000;
        } else {
            s = 10000;
        }
        E = s;
        F = true;
    }

    public o74(Context context, nib nibVar, nib nibVar2) {
        short s;
        s10 s10Var = new s10(context, (byte) 4);
        j60 j60Var = new j60((byte) 3);
        s10 s10Var2 = new s10(context, (byte) 5);
        v41 v41Var = new v41((byte) 6);
        context.getClass();
        this.a = context;
        this.c = nibVar;
        this.d = nibVar2;
        this.e = s10Var;
        this.f = j60Var;
        this.g = s10Var2;
        this.h = v41Var;
        this.i = pjf.B();
        this.k = i10.i;
        this.l = true;
        this.m = true;
        this.n = b3a.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = gz9.b;
        this.s = new dd3(pjf.X(20L), pjf.X(500L));
        this.b = xjb.a;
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
        new yj2();
        this.C = true;
        this.D = true;
    }

    public final e84 a() {
        a7i.q(!this.A);
        this.A = true;
        return new e84(this);
    }

    public final void b() {
        a7i.q(!this.A);
        this.C = false;
    }

    public final void c(fd3 fd3Var) {
        a7i.q(!this.A);
        fd3Var.getClass();
        this.f = new id3(fd3Var, (byte) 1);
    }

    public final void d(qe3 qe3Var) {
        a7i.q(!this.A);
        qe3Var.getClass();
        this.e = new id3(qe3Var, (byte) 3);
    }

    public o74(Context context, ff9 ff9Var) {
        this(context, new id3(ff9Var, (byte) 5), new s10(context, (byte) 1));
    }

    public o74(Context context) {
        this(context, new s10(context, (byte) 2), new s10(context, (byte) 3));
    }
}
