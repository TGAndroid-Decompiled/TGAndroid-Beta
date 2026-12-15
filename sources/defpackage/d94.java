package defpackage;

import android.os.Bundle;
public final class d94 extends Exception {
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
    public final c67 r;
    public final boolean s;

    static {
        String str = smc.a;
        w = "0";
        x = "1";
        y = "2";
        E = "3";
        F = "4";
        G = "5";
    }

    public d94(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.is4 r19, int r20, defpackage.c67 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.<init>(int, java.lang.Throwable, int, java.lang.String, int, is4, int, c67, boolean):void");
    }

    public final d94 a(c67 c67Var) {
        String message = getMessage();
        String str = smc.a;
        return new d94(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, c67Var, this.b, this.s);
    }

    public d94(String str, Throwable th, int i, int i2, String str2, int i3, is4 is4Var, int i4, c67 c67Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        o7f.f(!z || i2 == 1);
        o7f.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = is4Var;
        this.n = i4;
        this.r = c67Var;
        this.s = z;
    }

    public d94(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
