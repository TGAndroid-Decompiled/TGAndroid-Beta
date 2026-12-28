package defpackage;

import org.telegram.messenger.Utilities;
public final class ek7 implements Runnable {
    public final int H;
    public final boolean I;
    public final boolean J;
    public final xl7 a;
    public final vne b;
    public final wne c;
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

    public ek7(xl7 xl7Var, vne vneVar, wne wneVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = xl7Var;
        this.b = vneVar;
        this.c = wneVar;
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
        xl7 xl7Var = this.a;
        vne vneVar = this.b;
        wne wneVar = this.c;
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
        wne.a(vneVar);
        vne d = wne.d(wneVar, "MessagesStorage.getMessages");
        zk7 g0 = xl7Var.g0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, wneVar);
        wne.a(d);
        Utilities.d.b(new yj7(wne.d(wneVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), g0, (byte) 6));
    }
}
