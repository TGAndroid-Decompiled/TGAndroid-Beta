package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class h8a extends j3a {
    public final AtomicReferenceArray g;

    public h8a(long j, h8a h8aVar, int i) {
        super(j, h8aVar, i);
        this.g = new AtomicReferenceArray(g8a.f);
    }

    @Override
    public final int g() {
        return g8a.f;
    }

    @Override
    public final void h(int i, ux2 ux2Var) {
        this.g.set(i, g8a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
