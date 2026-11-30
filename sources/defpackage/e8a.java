package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class e8a extends z2a {
    public final AtomicReferenceArray g;

    public e8a(long j, e8a e8aVar, int i) {
        super(j, e8aVar, i);
        this.g = new AtomicReferenceArray(d8a.f);
    }

    @Override
    public final int g() {
        return d8a.f;
    }

    @Override
    public final void h(int i, xx2 xx2Var) {
        this.g.set(i, d8a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
