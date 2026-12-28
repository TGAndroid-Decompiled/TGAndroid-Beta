package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class soh extends q4i {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public soh(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(z1i z1iVar, z1i z1iVar2) {
        this.b.lazySet(z1iVar, z1iVar2);
    }

    @Override
    public final void b(z1i z1iVar, Thread thread) {
        this.a.lazySet(z1iVar, thread);
    }

    @Override
    public final boolean c(a7i a7iVar, heh hehVar, heh hehVar2) {
        return m8i.a(this.d, a7iVar, hehVar, hehVar2);
    }

    @Override
    public final boolean d(a7i a7iVar, Object obj, Object obj2) {
        return m8i.a(this.e, a7iVar, obj, obj2);
    }

    @Override
    public final boolean e(a7i a7iVar, z1i z1iVar, z1i z1iVar2) {
        return m8i.a(this.c, a7iVar, z1iVar, z1iVar2);
    }
}
