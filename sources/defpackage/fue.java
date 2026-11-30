package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class fue extends v8f {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public fue(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(m7f m7fVar, m7f m7fVar2) {
        this.b.lazySet(m7fVar, m7fVar2);
    }

    @Override
    public final void b(m7f m7fVar, Thread thread) {
        this.a.lazySet(m7fVar, thread);
    }

    @Override
    public final boolean c(mcf mcfVar, tje tjeVar, tje tjeVar2) {
        return daf.a(this.d, mcfVar, tjeVar, tjeVar2);
    }

    @Override
    public final boolean d(mcf mcfVar, Object obj, Object obj2) {
        return daf.a(this.e, mcfVar, obj, obj2);
    }

    @Override
    public final boolean e(mcf mcfVar, m7f m7fVar, m7f m7fVar2) {
        return daf.a(this.c, mcfVar, m7fVar, m7fVar2);
    }
}
