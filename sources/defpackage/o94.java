package defpackage;

import android.os.Bundle;
public final class o94 extends Exception {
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
    public final et4 h;
    public final int n;
    public final h77 r;
    public final boolean s;

    static {
        String str = lbf.a;
        w = "0";
        x = "1";
        y = "2";
        H = "3";
        I = "4";
        J = "5";
    }

    public o94(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.et4 r19, int r20, defpackage.h77 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o94.<init>(int, java.lang.Throwable, int, java.lang.String, int, et4, int, h77, boolean):void");
    }

    public final o94 a(h77 h77Var) {
        String message = getMessage();
        String str = lbf.a;
        return new o94(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, h77Var, this.b, this.s);
    }

    public o94(String str, Throwable th, int i, int i2, String str2, int i3, et4 et4Var, int i4, h77 h77Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        wyh.f(!z || i2 == 1);
        wyh.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = et4Var;
        this.n = i4;
        this.r = h77Var;
        this.s = z;
    }

    public o94(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
