package defpackage;

import android.os.Bundle;
public final class n84 extends Exception {
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String w;
    public static final String x;
    public static final String y;
    public final int a;
    public final long b;
    public final Bundle c;
    public final byte d;
    public final String e;
    public final int f;
    public final ur4 h;
    public final int n;
    public final n57 r;
    public final boolean s;

    static {
        String str = wkc.a;
        w = "0";
        x = "1";
        y = "2";
        E = "3";
        F = "4";
        G = "5";
    }

    public n84(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.ur4 r19, int r20, defpackage.n57 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n84.<init>(int, java.lang.Throwable, int, java.lang.String, int, ur4, int, n57, boolean):void");
    }

    public final n84 a(n57 n57Var) {
        String message = getMessage();
        String str = wkc.a;
        return new n84(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, n57Var, this.b, this.s);
    }

    public n84(String str, Throwable th, int i, int i2, String str2, int i3, ur4 ur4Var, int i4, n57 n57Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        p5f.f(!z || i2 == 1);
        p5f.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = ur4Var;
        this.n = i4;
        this.r = n57Var;
        this.s = z;
    }

    public n84(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
