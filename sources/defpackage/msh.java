package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class msh extends h8i {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public msh(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(s5i s5iVar, s5i s5iVar2) {
        this.b.lazySet(s5iVar, s5iVar2);
    }

    @Override
    public final void b(s5i s5iVar, Thread thread) {
        this.a.lazySet(s5iVar, thread);
    }

    @Override
    public final boolean c(tai taiVar, bih bihVar, bih bihVar2) {
        return eci.a(this.d, taiVar, bihVar, bihVar2);
    }

    @Override
    public final boolean d(tai taiVar, Object obj, Object obj2) {
        return eci.a(this.e, taiVar, obj, obj2);
    }

    @Override
    public final boolean e(tai taiVar, s5i s5iVar, s5i s5iVar2) {
        return eci.a(this.c, taiVar, s5iVar, s5iVar2);
    }
}
