package defpackage;

import android.os.Bundle;
public final class a94 extends Exception {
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
    public final is4 h;
    public final int n;
    public final f77 r;
    public final boolean s;

    static {
        String str = spc.a;
        w = "0";
        x = "1";
        y = "2";
        E = "3";
        F = "4";
        G = "5";
    }

    public a94(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.is4 r19, int r20, defpackage.f77 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a94.<init>(int, java.lang.Throwable, int, java.lang.String, int, is4, int, f77, boolean):void");
    }

    public final a94 a(f77 f77Var) {
        String message = getMessage();
        String str = spc.a;
        return new a94(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, f77Var, this.b, this.s);
    }

    public a94(String str, Throwable th, int i, int i2, String str2, int i3, is4 is4Var, int i4, f77 f77Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        vaf.f(!z || i2 == 1);
        vaf.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = is4Var;
        this.n = i4;
        this.r = f77Var;
        this.s = z;
    }

    public a94(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
