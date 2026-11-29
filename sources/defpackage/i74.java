package defpackage;

import android.os.Bundle;
public final class i74 extends Exception {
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
    public final np4 h;
    public final int n;
    public final s17 r;
    public final boolean s;

    static {
        String str = ifc.a;
        w = "0";
        x = "1";
        y = "2";
        E = "3";
        F = "4";
        G = "5";
    }

    public i74(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.np4 r19, int r20, defpackage.s17 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i74.<init>(int, java.lang.Throwable, int, java.lang.String, int, np4, int, s17, boolean):void");
    }

    public final i74 a(s17 s17Var) {
        String message = getMessage();
        String str = ifc.a;
        return new i74(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, s17Var, this.b, this.s);
    }

    public i74(String str, Throwable th, int i, int i2, String str2, int i3, np4 np4Var, int i4, s17 s17Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        kze.f(!z || i2 == 1);
        kze.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = np4Var;
        this.n = i4;
        this.r = s17Var;
        this.s = z;
    }

    public i74(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
