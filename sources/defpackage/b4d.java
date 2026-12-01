package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class b4d implements RequestTimeDelegate {
    public final d4d a;
    public final c4d b;

    public b4d(d4d d4dVar, c4d c4dVar) {
        this.a = d4dVar;
        this.b = c4dVar;
    }

    @Override
    public final void run(long j) {
        gl.d3(new kab(this.a, this.b, j, (byte) 15));
    }
}
