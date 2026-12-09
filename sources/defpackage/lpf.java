package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class lpf extends nif {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public lpf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final kpf a(qpf qpfVar) {
        return (kpf) this.d.getAndSet(qpfVar, kpf.d);
    }

    @Override
    public final opf b(qpf qpfVar) {
        return (opf) this.c.getAndSet(qpfVar, opf.c);
    }

    @Override
    public final void c(opf opfVar, opf opfVar2) {
        this.b.lazySet(opfVar, opfVar2);
    }

    @Override
    public final void d(opf opfVar, Thread thread) {
        this.a.lazySet(opfVar, thread);
    }

    @Override
    public final boolean e(qpf qpfVar, kpf kpfVar, kpf kpfVar2) {
        return pif.a(this.d, qpfVar, kpfVar, kpfVar2);
    }

    @Override
    public final boolean f(qpf qpfVar, Object obj, Object obj2) {
        return pif.a(this.e, qpfVar, obj, obj2);
    }

    @Override
    public final boolean g(qpf qpfVar, opf opfVar, opf opfVar2) {
        return pif.a(this.c, qpfVar, opfVar, opfVar2);
    }
}
