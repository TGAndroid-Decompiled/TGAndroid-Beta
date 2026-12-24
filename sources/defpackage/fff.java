package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class fff extends luf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public fff(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(lsf lsfVar, lsf lsfVar2) {
        this.b.lazySet(lsfVar, lsfVar2);
    }

    @Override
    public final void b(lsf lsfVar, Thread thread) {
        this.a.lazySet(lsfVar, thread);
    }

    @Override
    public final boolean c(mxf mxfVar, u4f u4fVar, u4f u4fVar2) {
        return ywf.a(this.d, mxfVar, u4fVar, u4fVar2);
    }

    @Override
    public final boolean d(mxf mxfVar, Object obj, Object obj2) {
        return ywf.a(this.e, mxfVar, obj, obj2);
    }

    @Override
    public final boolean e(mxf mxfVar, lsf lsfVar, lsf lsfVar2) {
        return ywf.a(this.c, mxfVar, lsfVar, lsfVar2);
    }
}
