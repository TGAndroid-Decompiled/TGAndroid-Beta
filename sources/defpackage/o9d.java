package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class o9d implements RequestTimeDelegate {
    public final q9d a;
    public final p9d b;

    public o9d(q9d q9dVar, p9d p9dVar) {
        this.a = q9dVar;
        this.b = p9dVar;
    }

    @Override
    public final void run(long j) {
        bm.f3(new jfb(this.a, this.b, j, (byte) 15));
    }
}
