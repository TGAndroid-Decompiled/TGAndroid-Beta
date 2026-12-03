package defpackage;

import android.os.Bundle;
public final class f84 extends Exception {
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
    public final cr4 h;
    public final int n;
    public final r37 r;
    public final boolean s;

    static {
        String str = gic.a;
        w = "0";
        x = "1";
        y = "2";
        E = "3";
        F = "4";
        G = "5";
    }

    public f84(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, defpackage.cr4 r19, int r20, defpackage.r37 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.<init>(int, java.lang.Throwable, int, java.lang.String, int, cr4, int, r37, boolean):void");
    }

    public final f84 a(r37 r37Var) {
        String message = getMessage();
        String str = gic.a;
        return new f84(message, getCause(), this.a, this.d, this.e, this.f, this.h, this.n, r37Var, this.b, this.s);
    }

    public f84(String str, Throwable th, int i, int i2, String str2, int i3, cr4 cr4Var, int i4, r37 r37Var, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.a = i;
        this.c = bundle2;
        this.b = j;
        boolean z2 = false;
        v2f.f(!z || i2 == 1);
        v2f.f((th != null || i2 == 3) ? true : z2);
        this.d = i2;
        this.e = str2;
        this.f = i3;
        this.h = cr4Var;
        this.n = i4;
        this.r = r37Var;
        this.s = z;
    }

    public f84(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
