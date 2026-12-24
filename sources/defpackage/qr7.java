package defpackage;

import org.telegram.messenger.Utilities;
public final class qr7 implements Runnable {
    public final int H;
    public final boolean I;
    public final boolean J;
    public final et7 a;
    public final pdc b;
    public final qdc c;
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

    public qr7(et7 et7Var, pdc pdcVar, qdc qdcVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = et7Var;
        this.b = pdcVar;
        this.c = qdcVar;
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
        et7 et7Var = this.a;
        pdc pdcVar = this.b;
        qdc qdcVar = this.c;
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
        qdc.a(pdcVar);
        pdc d = qdc.d(qdcVar, "MessagesStorage.getMessages");
        is7 f0 = et7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, qdcVar);
        qdc.a(d);
        Utilities.d.b(new ar7(qdc.d(qdcVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 7));
    }
}
