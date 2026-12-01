package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class axe extends rbf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public axe(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(gaf gafVar, gaf gafVar2) {
        this.b.lazySet(gafVar, gafVar2);
    }

    @Override
    public final void b(gaf gafVar, Thread thread) {
        this.a.lazySet(gafVar, thread);
    }

    @Override
    public final boolean c(gff gffVar, ome omeVar, ome omeVar2) {
        return adf.a(this.d, gffVar, omeVar, omeVar2);
    }

    @Override
    public final boolean d(gff gffVar, Object obj, Object obj2) {
        return adf.a(this.e, gffVar, obj, obj2);
    }

    @Override
    public final boolean e(gff gffVar, gaf gafVar, gaf gafVar2) {
        return adf.a(this.c, gffVar, gafVar, gafVar2);
    }
}
