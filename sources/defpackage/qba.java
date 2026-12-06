package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class qba extends k6a {
    public final AtomicReferenceArray g;

    public qba(long j, qba qbaVar, int i) {
        super(j, qbaVar, i);
        this.g = new AtomicReferenceArray(pba.f);
    }

    @Override
    public final int g() {
        return pba.f;
    }

    @Override
    public final void h(int i, oz2 oz2Var) {
        this.g.set(i, pba.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
