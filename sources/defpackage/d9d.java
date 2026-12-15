package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class d9d implements RequestTimeDelegate {
    public final f9d a;
    public final e9d b;

    public d9d(f9d f9dVar, e9d e9dVar) {
        this.a = f9dVar;
        this.b = e9dVar;
    }

    @Override
    public final void run(long j) {
        bm.f3(new ffb(this.a, this.b, j, (byte) 15));
    }
}
