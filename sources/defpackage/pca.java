package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class pca extends p7a {
    public final AtomicReferenceArray g;

    public pca(long j, pca pcaVar, int i) {
        super(j, pcaVar, i);
        this.g = new AtomicReferenceArray(oca.f);
    }

    @Override
    public final int g() {
        return oca.f;
    }

    @Override
    public final void h(int i, hz2 hz2Var) {
        this.g.set(i, oca.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
