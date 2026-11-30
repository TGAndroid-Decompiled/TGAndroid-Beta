package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class g1d implements RequestTimeDelegate {
    public final i1d a;
    public final h1d b;

    public g1d(i1d i1dVar, h1d h1dVar) {
        this.a = i1dVar;
        this.b = h1dVar;
    }

    @Override
    public final void run(long j) {
        gl.d3(new z7b(this.a, this.b, j, (byte) 15));
    }
}
