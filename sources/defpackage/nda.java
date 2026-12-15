package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class nda extends i8a {
    public final AtomicReferenceArray g;

    public nda(long j, nda ndaVar, int i) {
        super(j, ndaVar, i);
        this.g = new AtomicReferenceArray(mda.f);
    }

    @Override
    public final int g() {
        return mda.f;
    }

    @Override
    public final void h(int i, d03 d03Var) {
        this.g.set(i, mda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
