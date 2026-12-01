package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class h9a extends b4a {
    public final AtomicReferenceArray g;

    public h9a(long j, h9a h9aVar, int i) {
        super(j, h9aVar, i);
        this.g = new AtomicReferenceArray(g9a.f);
    }

    @Override
    public final int g() {
        return g9a.f;
    }

    @Override
    public final void h(int i, qy2 qy2Var) {
        this.g.set(i, g9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
