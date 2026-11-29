package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class rue extends h9f {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public rue(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(y7f y7fVar, y7f y7fVar2) {
        this.b.lazySet(y7fVar, y7fVar2);
    }

    @Override
    public final void b(y7f y7fVar, Thread thread) {
        this.a.lazySet(y7fVar, thread);
    }

    @Override
    public final boolean c(ycf ycfVar, gke gkeVar, gke gkeVar2) {
        return paf.a(this.d, ycfVar, gkeVar, gkeVar2);
    }

    @Override
    public final boolean d(ycf ycfVar, Object obj, Object obj2) {
        return paf.a(this.e, ycfVar, obj, obj2);
    }

    @Override
    public final boolean e(ycf ycfVar, y7f y7fVar, y7f y7fVar2) {
        return paf.a(this.c, ycfVar, y7fVar, y7fVar2);
    }
}
