package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class q9d implements RequestTimeDelegate {
    public final s9d a;
    public final r9d b;

    public q9d(s9d s9dVar, r9d r9dVar) {
        this.a = s9dVar;
        this.b = r9dVar;
    }

    @Override
    public final void run(long j) {
        bm.f3(new lfb(this.a, this.b, j, (byte) 15));
    }
}
