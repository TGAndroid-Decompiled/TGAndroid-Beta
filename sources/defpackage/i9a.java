package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class i9a extends c4a {
    public final AtomicReferenceArray g;

    public i9a(long j, i9a i9aVar, int i) {
        super(j, i9aVar, i);
        this.g = new AtomicReferenceArray(h9a.f);
    }

    @Override
    public final int g() {
        return h9a.f;
    }

    @Override
    public final void h(int i, qy2 qy2Var) {
        this.g.set(i, h9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
