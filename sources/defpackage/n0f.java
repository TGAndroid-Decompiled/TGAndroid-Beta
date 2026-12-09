package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class n0f extends jff {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public n0f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(udf udfVar, udf udfVar2) {
        this.b.lazySet(udfVar, udfVar2);
    }

    @Override
    public final void b(udf udfVar, Thread thread) {
        this.a.lazySet(udfVar, thread);
    }

    @Override
    public final boolean c(uif uifVar, bqe bqeVar, bqe bqeVar2) {
        return bhf.a(this.d, uifVar, bqeVar, bqeVar2);
    }

    @Override
    public final boolean d(uif uifVar, Object obj, Object obj2) {
        return bhf.a(this.e, uifVar, obj, obj2);
    }

    @Override
    public final boolean e(uif uifVar, udf udfVar, udf udfVar2) {
        return bhf.a(this.c, uifVar, udfVar, udfVar2);
    }
}
