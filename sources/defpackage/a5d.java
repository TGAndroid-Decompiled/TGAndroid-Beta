package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class a5d implements RequestTimeDelegate {
    public final c5d a;
    public final b5d b;

    public a5d(c5d c5dVar, b5d b5dVar) {
        this.a = c5dVar;
        this.b = b5dVar;
    }

    @Override
    public final void run(long j) {
        ol.d3(new dbb(this.a, this.b, j, (byte) 15));
    }
}
