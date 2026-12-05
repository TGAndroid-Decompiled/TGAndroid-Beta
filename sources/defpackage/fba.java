package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class fba extends a6a {
    public final AtomicReferenceArray g;

    public fba(long j, fba fbaVar, int i) {
        super(j, fbaVar, i);
        this.g = new AtomicReferenceArray(eba.f);
    }

    @Override
    public final int g() {
        return eba.f;
    }

    @Override
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, eba.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
