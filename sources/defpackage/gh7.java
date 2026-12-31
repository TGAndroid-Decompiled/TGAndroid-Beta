package defpackage;

import org.telegram.messenger.Utilities;
public final class gh7 implements Runnable {
    public final int H;
    public final boolean I;
    public final boolean J;
    public final wi7 a;
    public final tze b;
    public final uze c;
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

    public gh7(wi7 wi7Var, tze tzeVar, uze uzeVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = wi7Var;
        this.b = tzeVar;
        this.c = uzeVar;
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
        wi7 wi7Var = this.a;
        tze tzeVar = this.b;
        uze uzeVar = this.c;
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
        uze.a(tzeVar);
        tze d = uze.d(uzeVar, "MessagesStorage.getMessages");
        zh7 h0 = wi7Var.h0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, uzeVar);
        uze.a(d);
        Utilities.d.b(new zf7(uze.d(uzeVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), h0, (byte) 9));
    }
}
