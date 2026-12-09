package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class r7d implements RequestTimeDelegate {
    public final t7d a;
    public final s7d b;

    public r7d(t7d t7dVar, s7d s7dVar) {
        this.a = t7dVar;
        this.b = s7dVar;
    }

    @Override
    public final void run(long j) {
        bm.f3(new ydb(this.a, this.b, j, (byte) 15));
    }
}
