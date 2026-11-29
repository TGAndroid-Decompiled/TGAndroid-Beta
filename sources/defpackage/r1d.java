package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class r1d implements RequestTimeDelegate {
    public final t1d a;
    public final s1d b;

    public r1d(t1d t1dVar, s1d s1dVar) {
        this.a = t1dVar;
        this.b = s1dVar;
    }

    @Override
    public final void run(long j) {
        hm.c3(new g8b(this.a, this.b, j, (byte) 15));
    }
}
