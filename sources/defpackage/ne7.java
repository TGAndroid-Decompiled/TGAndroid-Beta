package defpackage;

import java.util.ArrayList;
public final class ne7 implements Runnable {
    public final int H;
    public final int I;
    public final int J;
    public final gg7 a;
    public final long b;
    public final int c;
    public final ArrayList d;
    public final boolean e;
    public final int f;
    public final int h;
    public final int n;
    public final int r;
    public final int s;
    public final boolean w;
    public final int x;
    public final int y;

    public ne7(gg7 gg7Var, long j, int i, ArrayList arrayList, boolean z, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, int i8, int i9, int i10, int i11) {
        this.a = gg7Var;
        this.b = j;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = i5;
        this.s = i6;
        this.w = z2;
        this.x = i7;
        this.y = i8;
        this.H = i9;
        this.I = i10;
        this.J = i11;
    }

    @Override
    public final void run() {
        this.a.getNotificationCenter().k(ws7.C, Long.valueOf(this.b), Integer.valueOf(this.c), this.d, Boolean.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.h), Integer.valueOf(this.n), Integer.valueOf(this.r), Integer.valueOf(this.s), Boolean.valueOf(this.w), Integer.valueOf(this.x), Integer.valueOf(this.y), Integer.valueOf(this.H), Integer.valueOf(this.I), Integer.valueOf(this.J));
    }
}
