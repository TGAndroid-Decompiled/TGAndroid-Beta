package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class i7d implements RequestTimeDelegate {
    public final k7d a;
    public final j7d b;

    public i7d(k7d k7dVar, j7d j7dVar) {
        this.a = k7dVar;
        this.b = j7dVar;
    }

    @Override
    public final void run(long j) {
        am.f3(new tdb(this.a, this.b, j, (byte) 15));
    }
}
