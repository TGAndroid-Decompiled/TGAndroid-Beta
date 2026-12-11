package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class dca extends y6a {
    public final AtomicReferenceArray g;

    public dca(long j, dca dcaVar, int i) {
        super(j, dcaVar, i);
        this.g = new AtomicReferenceArray(cca.f);
    }

    @Override
    public final int g() {
        return cca.f;
    }

    @Override
    public final void h(int i, qz2 qz2Var) {
        this.g.set(i, cca.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
