package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class t5f extends okf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public t5f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(ajf ajfVar, ajf ajfVar2) {
        this.b.lazySet(ajfVar, ajfVar2);
    }

    @Override
    public final void b(ajf ajfVar, Thread thread) {
        this.a.lazySet(ajfVar, thread);
    }

    @Override
    public final boolean c(aof aofVar, ive iveVar, ive iveVar2) {
        return emf.a(this.d, aofVar, iveVar, iveVar2);
    }

    @Override
    public final boolean d(aof aofVar, Object obj, Object obj2) {
        return emf.a(this.e, aofVar, obj, obj2);
    }

    @Override
    public final boolean e(aof aofVar, ajf ajfVar, ajf ajfVar2) {
        return emf.a(this.c, aofVar, ajfVar, ajfVar2);
    }
}
