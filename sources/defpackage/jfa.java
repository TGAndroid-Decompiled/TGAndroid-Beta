package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class jfa extends daa {
    public final AtomicReferenceArray g;

    public jfa(long j, jfa jfaVar, int i) {
        super(j, jfaVar, i);
        this.g = new AtomicReferenceArray(ifa.f);
    }

    @Override
    public final int g() {
        return ifa.f;
    }

    @Override
    public final void h(int i, a03 a03Var) {
        this.g.set(i, ifa.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
