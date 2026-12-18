package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class scf extends yrf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public scf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(ypf ypfVar, ypf ypfVar2) {
        this.b.lazySet(ypfVar, ypfVar2);
    }

    @Override
    public final void b(ypf ypfVar, Thread thread) {
        this.a.lazySet(ypfVar, thread);
    }

    @Override
    public final boolean c(zuf zufVar, g2f g2fVar, g2f g2fVar2) {
        return luf.a(this.d, zufVar, g2fVar, g2fVar2);
    }

    @Override
    public final boolean d(zuf zufVar, Object obj, Object obj2) {
        return luf.a(this.e, zufVar, obj, obj2);
    }

    @Override
    public final boolean e(zuf zufVar, ypf ypfVar, ypf ypfVar2) {
        return luf.a(this.c, zufVar, ypfVar, ypfVar2);
    }
}
