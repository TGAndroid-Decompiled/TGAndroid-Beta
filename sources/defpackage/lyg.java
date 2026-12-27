package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class lyg extends vdh {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public lyg(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(rbh rbhVar, rbh rbhVar2) {
        this.b.lazySet(rbhVar, rbhVar2);
    }

    @Override
    public final void b(rbh rbhVar, Thread thread) {
        this.a.lazySet(rbhVar, thread);
    }

    @Override
    public final boolean c(sgh sghVar, aog aogVar, aog aogVar2) {
        return ngh.a(this.d, sghVar, aogVar, aogVar2);
    }

    @Override
    public final boolean d(sgh sghVar, Object obj, Object obj2) {
        return ngh.a(this.e, sghVar, obj, obj2);
    }

    @Override
    public final boolean e(sgh sghVar, rbh rbhVar, rbh rbhVar2) {
        return ngh.a(this.c, sghVar, rbhVar, rbhVar2);
    }
}
