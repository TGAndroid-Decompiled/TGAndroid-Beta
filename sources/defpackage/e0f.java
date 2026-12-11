package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class e0f extends bff {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public e0f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(mdf mdfVar, mdf mdfVar2) {
        this.b.lazySet(mdfVar, mdfVar2);
    }

    @Override
    public final void b(mdf mdfVar, Thread thread) {
        this.a.lazySet(mdfVar, thread);
    }

    @Override
    public final boolean c(mif mifVar, tpe tpeVar, tpe tpeVar2) {
        return tgf.a(this.d, mifVar, tpeVar, tpeVar2);
    }

    @Override
    public final boolean d(mif mifVar, Object obj, Object obj2) {
        return tgf.a(this.e, mifVar, obj, obj2);
    }

    @Override
    public final boolean e(mif mifVar, mdf mdfVar, mdf mdfVar2) {
        return tgf.a(this.c, mifVar, mdfVar, mdfVar2);
    }
}
