package defpackage;

import org.telegram.messenger.Utilities;
public final class lk7 implements Runnable {
    public final int E;
    public final boolean F;
    public final boolean G;
    public final zl7 a;
    public final x2c b;
    public final y2c c;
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

    public lk7(zl7 zl7Var, x2c x2cVar, y2c y2cVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = zl7Var;
        this.b = x2cVar;
        this.c = y2cVar;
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
        this.E = i8;
        this.F = z;
        this.G = z2;
    }

    @Override
    public final void run() {
        zl7 zl7Var = this.a;
        x2c x2cVar = this.b;
        y2c y2cVar = this.c;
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
        int i8 = this.E;
        boolean z = this.F;
        boolean z2 = this.G;
        y2c.a(x2cVar);
        x2c d = y2c.d(y2cVar, "MessagesStorage.getMessages");
        cl7 f0 = zl7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, y2cVar);
        y2c.a(d);
        Utilities.d.b(new af7(y2c.d(y2cVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 26));
    }
}
