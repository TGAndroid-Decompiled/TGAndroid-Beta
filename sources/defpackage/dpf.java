package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class dpf extends fif {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public dpf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final cpf a(ipf ipfVar) {
        return (cpf) this.d.getAndSet(ipfVar, cpf.d);
    }

    @Override
    public final gpf b(ipf ipfVar) {
        return (gpf) this.c.getAndSet(ipfVar, gpf.c);
    }

    @Override
    public final void c(gpf gpfVar, gpf gpfVar2) {
        this.b.lazySet(gpfVar, gpfVar2);
    }

    @Override
    public final void d(gpf gpfVar, Thread thread) {
        this.a.lazySet(gpfVar, thread);
    }

    @Override
    public final boolean e(ipf ipfVar, cpf cpfVar, cpf cpfVar2) {
        return hif.a(this.d, ipfVar, cpfVar, cpfVar2);
    }

    @Override
    public final boolean f(ipf ipfVar, Object obj, Object obj2) {
        return hif.a(this.e, ipfVar, obj, obj2);
    }

    @Override
    public final boolean g(ipf ipfVar, gpf gpfVar, gpf gpfVar2) {
        return hif.a(this.c, ipfVar, gpfVar, gpfVar2);
    }
}
