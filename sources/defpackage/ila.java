package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class ila extends bga {
    public final AtomicReferenceArray g;

    public ila(long j, ila ilaVar, int i) {
        super(j, ilaVar, i);
        this.g = new AtomicReferenceArray(hla.f);
    }

    @Override
    public final int g() {
        return hla.f;
    }

    @Override
    public final void h(int i, i13 i13Var) {
        this.g.set(i, hla.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
