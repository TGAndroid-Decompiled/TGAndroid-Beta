package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class e9a extends y3a {
    public final AtomicReferenceArray g;

    public e9a(long j, e9a e9aVar, int i) {
        super(j, e9aVar, i);
        this.g = new AtomicReferenceArray(d9a.f);
    }

    @Override
    public final int g() {
        return d9a.f;
    }

    @Override
    public final void h(int i, qy2 qy2Var) {
        this.g.set(i, d9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
