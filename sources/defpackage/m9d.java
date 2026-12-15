package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class m9d implements RequestTimeDelegate {
    public final o9d a;
    public final n9d b;

    public m9d(o9d o9dVar, n9d n9dVar) {
        this.a = o9dVar;
        this.b = n9dVar;
    }

    @Override
    public final void run(long j) {
        bm.f3(new ifb(this.a, this.b, j, (byte) 15));
    }
}
