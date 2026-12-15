package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class hda extends c8a {
    public final AtomicReferenceArray g;

    public hda(long j, hda hdaVar, int i) {
        super(j, hdaVar, i);
        this.g = new AtomicReferenceArray(gda.f);
    }

    @Override
    public final int g() {
        return gda.f;
    }

    @Override
    public final void h(int i, d03 d03Var) {
        this.g.set(i, gda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
