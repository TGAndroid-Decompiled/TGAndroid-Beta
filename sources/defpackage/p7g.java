package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class p7g implements RequestTimeDelegate {
    public final r7g a;
    public final q7g b;

    public p7g(r7g r7gVar, q7g q7gVar) {
        this.a = r7gVar;
        this.b = q7gVar;
    }

    @Override
    public final void run(long j) {
        pm.h3(new nx9(this.a, this.b, j, (byte) 21));
    }
}
