package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class c4d implements RequestTimeDelegate {
    public final e4d a;
    public final d4d b;

    public c4d(e4d e4dVar, d4d d4dVar) {
        this.a = e4dVar;
        this.b = d4dVar;
    }

    @Override
    public final void run(long j) {
        gl.d3(new lab(this.a, this.b, j, (byte) 15));
    }
}
