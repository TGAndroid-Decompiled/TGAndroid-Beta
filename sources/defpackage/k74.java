package defpackage;

import android.os.Bundle;
public final class k74 extends Exception {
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
    public final jq4 h;
    public final int n;
    public final y27 r;
    public final boolean s;

    static {
        String str = ghc.a;
        w = "0";
        x = "1";
        y = "2";
        E = "3";
        F = "4";
        G = "5";
    }

    public k74(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.jq4 r19, int r20, defpackage.y27 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k74.<init>(int, java.lang.Throwable, int, java.lang.String, int, jq4, int, y27, boolean):void");
    }

    public final k74 a(y27 y27Var) {
        String message = getMessage();
        String str = ghc.a;
        return new k74(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, y27Var, this.b, this.s);
    }

    public k74(String str, Throwable th, int i, int i2, String str2, int i3, jq4 jq4Var, int i4, y27 y27Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        u1f.f(!z || i2 == 1);
        u1f.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = jq4Var;
        this.n = i4;
        this.r = y27Var;
        this.s = z;
    }

    public k74(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
