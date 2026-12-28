package defpackage;

import android.os.Bundle;
public final class n94 extends Exception {
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String w;
    public static final String x;
    public static final String y;
    public final int a;
    public final long b;
    public final Bundle c;
    public final byte d;
    public final String e;
    public final int f;
    public final dt4 h;
    public final int n;
    public final a67 r;
    public final boolean s;

    static {
        String str = t7f.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    public n94(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.dt4 r19, int r20, defpackage.a67 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n94.<init>(int, java.lang.Throwable, int, java.lang.String, int, dt4, int, a67, boolean):void");
    }

    public final n94 a(a67 a67Var) {
        String message = getMessage();
        String str = t7f.a;
        return new n94(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, a67Var, this.b, this.s);
    }

    public n94(String str, Throwable th, int i, int i2, String str2, int i3, dt4 dt4Var, int i4, a67 a67Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        evh.f(!z || i2 == 1);
        evh.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = dt4Var;
        this.n = i4;
        this.r = a67Var;
        this.s = z;
    }

    public n94(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
