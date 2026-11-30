package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class djf extends ubf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public djf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final cjf a(ijf ijfVar) {
        return (cjf) this.d.getAndSet(ijfVar, cjf.d);
    }

    @Override
    public final gjf b(ijf ijfVar) {
        return (gjf) this.c.getAndSet(ijfVar, gjf.c);
    }

    @Override
    public final void c(gjf gjfVar, gjf gjfVar2) {
        this.b.lazySet(gjfVar, gjfVar2);
    }

    @Override
    public final void d(gjf gjfVar, Thread thread) {
        this.a.lazySet(gjfVar, thread);
    }

    @Override
    public final boolean e(ijf ijfVar, cjf cjfVar, cjf cjfVar2) {
        return wbf.a(this.d, ijfVar, cjfVar, cjfVar2);
    }

    @Override
    public final boolean f(ijf ijfVar, Object obj, Object obj2) {
        return wbf.a(this.e, ijfVar, obj, obj2);
    }

    @Override
    public final boolean g(ijf ijfVar, gjf gjfVar, gjf gjfVar2) {
        return wbf.a(this.c, ijfVar, gjfVar, gjfVar2);
    }
}
