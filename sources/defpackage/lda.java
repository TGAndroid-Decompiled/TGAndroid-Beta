package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class lda extends g8a {
    public final AtomicReferenceArray g;

    public lda(long j, lda ldaVar, int i) {
        super(j, ldaVar, i);
        this.g = new AtomicReferenceArray(kda.f);
    }

    @Override
    public final int g() {
        return kda.f;
    }

    @Override
    public final void h(int i, d03 d03Var) {
        this.g.set(i, kda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
