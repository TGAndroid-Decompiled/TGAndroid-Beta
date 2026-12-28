package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class qdi extends e9i {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public qdi(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final pdi a(vdi vdiVar) {
        return (pdi) this.d.getAndSet(vdiVar, pdi.d);
    }

    @Override
    public final tdi b(vdi vdiVar) {
        return (tdi) this.c.getAndSet(vdiVar, tdi.c);
    }

    @Override
    public final void c(tdi tdiVar, tdi tdiVar2) {
        this.b.lazySet(tdiVar, tdiVar2);
    }

    @Override
    public final void d(tdi tdiVar, Thread thread) {
        this.a.lazySet(tdiVar, thread);
    }

    @Override
    public final boolean e(vdi vdiVar, pdi pdiVar, pdi pdiVar2) {
        return r9i.a(this.d, vdiVar, pdiVar, pdiVar2);
    }

    @Override
    public final boolean f(vdi vdiVar, Object obj, Object obj2) {
        return r9i.a(this.e, vdiVar, obj, obj2);
    }

    @Override
    public final boolean g(vdi vdiVar, tdi tdiVar, tdi tdiVar2) {
        return r9i.a(this.c, vdiVar, tdiVar, tdiVar2);
    }
}
