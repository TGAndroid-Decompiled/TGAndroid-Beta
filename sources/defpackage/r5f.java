package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class r5f implements RequestTimeDelegate {
    public final t5f a;
    public final s5f b;

    public r5f(t5f t5fVar, s5f s5fVar) {
        this.a = t5fVar;
        this.b = s5fVar;
    }

    @Override
    public final void run(long j) {
        an.h3(new nya(this.a, this.b, j, (byte) 20));
    }
}
