package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class h2f extends ehf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public h2f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(off offVar, off offVar2) {
        this.b.lazySet(offVar, offVar2);
    }

    @Override
    public final void b(off offVar, Thread thread) {
        this.a.lazySet(offVar, thread);
    }

    @Override
    public final boolean c(okf okfVar, wre wreVar, wre wreVar2) {
        return yif.a(this.d, okfVar, wreVar, wreVar2);
    }

    @Override
    public final boolean d(okf okfVar, Object obj, Object obj2) {
        return yif.a(this.e, okfVar, obj, obj2);
    }

    @Override
    public final boolean e(okf okfVar, off offVar, off offVar2) {
        return yif.a(this.c, okfVar, offVar, offVar2);
    }
}
