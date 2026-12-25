package defpackage;

import android.os.Bundle;
public final class hd4 extends Exception {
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
    public final gx4 h;
    public final int n;
    public final qc7 r;
    public final boolean s;

    static {
        String str = swc.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    public hd4(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.gx4 r19, int r20, defpackage.qc7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd4.<init>(int, java.lang.Throwable, int, java.lang.String, int, gx4, int, qc7, boolean):void");
    }

    public final hd4 a(qc7 qc7Var) {
        String message = getMessage();
        String str = swc.a;
        return new hd4(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, qc7Var, this.b, this.s);
    }

    public hd4(String str, Throwable th, int i, int i2, String str2, int i3, gx4 gx4Var, int i4, qc7 qc7Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        tjf.f(!z || i2 == 1);
        tjf.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = gx4Var;
        this.n = i4;
        this.r = qc7Var;
        this.s = z;
    }

    public hd4(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
