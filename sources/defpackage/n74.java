package defpackage;

import android.os.Bundle;
public final class n74 extends Exception {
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
    public final qq4 h;
    public final int n;
    public final k37 r;
    public final boolean s;

    static {
        String str = pjf.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    public n74(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.qq4 r19, int r20, defpackage.k37 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.<init>(int, java.lang.Throwable, int, java.lang.String, int, qq4, int, k37, boolean):void");
    }

    public final n74 a(k37 k37Var) {
        String message = getMessage();
        String str = pjf.a;
        return new n74(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, k37Var, this.b, this.s);
    }

    public n74(String str, Throwable th, int i, int i2, String str2, int i3, qq4 qq4Var, int i4, k37 k37Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        a7i.f(!z || i2 == 1);
        a7i.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = qq4Var;
        this.n = i4;
        this.r = k37Var;
        this.s = z;
    }

    public n74(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
