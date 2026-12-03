package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class b5d implements RequestTimeDelegate {
    public final d5d a;
    public final c5d b;

    public b5d(d5d d5dVar, c5d c5dVar) {
        this.a = d5dVar;
        this.b = c5dVar;
    }

    @Override
    public final void run(long j) {
        pl.e3(new ebb(this.a, this.b, j, (byte) 15));
    }
}
