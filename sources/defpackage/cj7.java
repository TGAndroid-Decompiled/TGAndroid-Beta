package defpackage;

import org.telegram.messenger.Utilities;
public final class cj7 implements Runnable {
    public final int E;
    public final boolean F;
    public final boolean G;
    public final gk7 a;
    public final j0c b;
    public final k0c c;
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

    public cj7(gk7 gk7Var, j0c j0cVar, k0c k0cVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = gk7Var;
        this.b = j0cVar;
        this.c = k0cVar;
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
        gk7 gk7Var = this.a;
        j0c j0cVar = this.b;
        k0c k0cVar = this.c;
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
        k0c.a(j0cVar);
        j0c d = k0c.d(k0cVar, "MessagesStorage.getMessages");
        jj7 f0 = gk7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, k0cVar);
        k0c.a(d);
        Utilities.d.b(new od7(k0c.d(k0cVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 23));
    }
}
