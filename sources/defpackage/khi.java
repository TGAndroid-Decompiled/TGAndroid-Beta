package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class khi extends wci {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public khi(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final jhi a(phi phiVar) {
        return (jhi) this.d.getAndSet(phiVar, jhi.d);
    }

    @Override
    public final nhi b(phi phiVar) {
        return (nhi) this.c.getAndSet(phiVar, nhi.c);
    }

    @Override
    public final void c(nhi nhiVar, nhi nhiVar2) {
        this.b.lazySet(nhiVar, nhiVar2);
    }

    @Override
    public final void d(nhi nhiVar, Thread thread) {
        this.a.lazySet(nhiVar, thread);
    }

    @Override
    public final boolean e(phi phiVar, jhi jhiVar, jhi jhiVar2) {
        return xci.a(this.d, phiVar, jhiVar, jhiVar2);
    }

    @Override
    public final boolean f(phi phiVar, Object obj, Object obj2) {
        return xci.a(this.e, phiVar, obj, obj2);
    }

    @Override
    public final boolean g(phi phiVar, nhi nhiVar, nhi nhiVar2) {
        return xci.a(this.c, phiVar, nhiVar, nhiVar2);
    }
}
