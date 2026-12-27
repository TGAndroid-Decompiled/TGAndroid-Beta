package defpackage;

import android.os.Bundle;
public final class cd4 extends Exception {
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
    public final cx4 h;
    public final int n;
    public final xc7 r;
    public final boolean s;

    static {
        String str = ghe.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    public cd4(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.cx4 r19, int r20, defpackage.xc7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.<init>(int, java.lang.Throwable, int, java.lang.String, int, cx4, int, xc7, boolean):void");
    }

    public final cd4 a(xc7 xc7Var) {
        String message = getMessage();
        String str = ghe.a;
        return new cd4(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, xc7Var, this.b, this.s);
    }

    public cd4(String str, Throwable th, int i, int i2, String str2, int i3, cx4 cx4Var, int i4, xc7 xc7Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        i4h.f(!z || i2 == 1);
        i4h.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = cx4Var;
        this.n = i4;
        this.r = xc7Var;
        this.s = z;
    }

    public cd4(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
