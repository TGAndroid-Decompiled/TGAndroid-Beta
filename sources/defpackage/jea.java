package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class jea extends k9a {
    public final AtomicReferenceArray g;

    public jea(long j, jea jeaVar, int i) {
        super(j, jeaVar, i);
        this.g = new AtomicReferenceArray(iea.f);
    }

    @Override
    public final int g() {
        return iea.f;
    }

    @Override
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, iea.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
