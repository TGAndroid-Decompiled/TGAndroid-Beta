package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class e7a extends a2a {
    public final AtomicReferenceArray g;

    public e7a(long j, e7a e7aVar, int i) {
        super(j, e7aVar, i);
        this.g = new AtomicReferenceArray(d7a.f);
    }

    @Override
    public final int g() {
        return d7a.f;
    }

    @Override
    public final void h(int i, sy2 sy2Var) {
        this.g.set(i, d7a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
