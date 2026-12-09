package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class kca extends e7a {
    public final AtomicReferenceArray g;

    public kca(long j, kca kcaVar, int i) {
        super(j, kcaVar, i);
        this.g = new AtomicReferenceArray(jca.f);
    }

    @Override
    public final int g() {
        return jca.f;
    }

    @Override
    public final void h(int i, tz2 tz2Var) {
        this.g.set(i, jca.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
