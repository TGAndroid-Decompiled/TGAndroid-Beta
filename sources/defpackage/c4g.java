package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class c4g extends xyf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public c4g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final b4g a(h4g h4gVar) {
        return (b4g) this.d.getAndSet(h4gVar, b4g.d);
    }

    @Override
    public final f4g b(h4g h4gVar) {
        return (f4g) this.c.getAndSet(h4gVar, f4g.c);
    }

    @Override
    public final void c(f4g f4gVar, f4g f4gVar2) {
        this.b.lazySet(f4gVar, f4gVar2);
    }

    @Override
    public final void d(f4g f4gVar, Thread thread) {
        this.a.lazySet(f4gVar, thread);
    }

    @Override
    public final boolean e(h4g h4gVar, b4g b4gVar, b4g b4gVar2) {
        return yyf.a(this.d, h4gVar, b4gVar, b4gVar2);
    }

    @Override
    public final boolean f(h4g h4gVar, Object obj, Object obj2) {
        return yyf.a(this.e, h4gVar, obj, obj2);
    }

    @Override
    public final boolean g(h4g h4gVar, f4g f4gVar, f4g f4gVar2) {
        return yyf.a(this.c, h4gVar, f4gVar, f4gVar2);
    }
}
