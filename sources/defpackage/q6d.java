package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class q6d implements RequestTimeDelegate {
    public final s6d a;
    public final r6d b;

    public q6d(s6d s6dVar, r6d r6dVar) {
        this.a = s6dVar;
        this.b = r6dVar;
    }

    @Override
    public final void run(long j) {
        pl.e3(new tcb(this.a, this.b, j, (byte) 15));
    }
}
