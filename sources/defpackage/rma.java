package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class rma extends jha {
    public final AtomicReferenceArray g;

    public rma(long j, rma rmaVar, int i) {
        super(j, rmaVar, i);
        this.g = new AtomicReferenceArray(qma.f);
    }

    @Override
    public final int g() {
        return qma.f;
    }

    @Override
    public final void h(int i, c23 c23Var) {
        this.g.set(i, qma.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
