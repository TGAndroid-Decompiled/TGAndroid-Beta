package defpackage;

import android.os.Bundle;
public final class dc4 extends Exception {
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
    public final ew4 h;
    public final int n;
    public final sb7 r;
    public final boolean s;

    static {
        String str = ovc.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    public dc4(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.ew4 r19, int r20, defpackage.sb7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc4.<init>(int, java.lang.Throwable, int, java.lang.String, int, ew4, int, sb7, boolean):void");
    }

    public final dc4 a(sb7 sb7Var) {
        String message = getMessage();
        String str = ovc.a;
        return new dc4(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, sb7Var, this.b, this.s);
    }

    public dc4(String str, Throwable th, int i, int i2, String str2, int i3, ew4 ew4Var, int i4, sb7 sb7Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        nif.f(!z || i2 == 1);
        nif.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = ew4Var;
        this.n = i4;
        this.r = sb7Var;
        this.s = z;
    }

    public dc4(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
