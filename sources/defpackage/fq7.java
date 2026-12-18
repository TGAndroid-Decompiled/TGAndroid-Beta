package defpackage;

import org.telegram.messenger.Utilities;
public final class fq7 implements Runnable {
    public final int H;
    public final boolean I;
    public final boolean J;
    public final sr7 a;
    public final kbc b;
    public final lbc c;
    public final long d;
    public final long e;
    public final int f;
    public final int h;
    public final int n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final long y;

    public fq7(sr7 sr7Var, kbc kbcVar, lbc lbcVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = sr7Var;
        this.b = kbcVar;
        this.c = lbcVar;
        this.d = j;
        this.e = j2;
        this.f = i;
        this.h = i2;
        this.n = i3;
        this.r = i4;
        this.s = i5;
        this.w = i6;
        this.x = i7;
        this.y = j3;
        this.H = i8;
        this.I = z;
        this.J = z2;
    }

    @Override
    public final void run() {
        sr7 sr7Var = this.a;
        kbc kbcVar = this.b;
        lbc lbcVar = this.c;
        long j = this.d;
        long j2 = this.e;
        int i = this.f;
        int i2 = this.h;
        int i3 = this.n;
        int i4 = this.r;
        int i5 = this.s;
        int i6 = this.w;
        int i7 = this.x;
        long j3 = this.y;
        int i8 = this.H;
        boolean z = this.I;
        boolean z2 = this.J;
        lbc.a(kbcVar);
        kbc d = lbc.d(lbcVar, "MessagesStorage.getMessages");
        wq7 f0 = sr7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, lbcVar);
        lbc.a(d);
        Utilities.d.b(new dq7(lbc.d(lbcVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 5));
    }
}
