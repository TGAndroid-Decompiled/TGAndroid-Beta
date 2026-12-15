package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class kda extends f8a {
    public final AtomicReferenceArray g;

    public kda(long j, kda kdaVar, int i) {
        super(j, kdaVar, i);
        this.g = new AtomicReferenceArray(jda.f);
    }

    @Override
    public final int g() {
        return jda.f;
    }

    @Override
    public final void h(int i, d03 d03Var) {
        this.g.set(i, jda.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
