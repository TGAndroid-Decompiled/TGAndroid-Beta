package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class pze extends jef {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public pze(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(vcf vcfVar, vcf vcfVar2) {
        this.b.lazySet(vcfVar, vcfVar2);
    }

    @Override
    public final void b(vcf vcfVar, Thread thread) {
        this.a.lazySet(vcfVar, thread);
    }

    @Override
    public final boolean c(vhf vhfVar, cpe cpeVar, cpe cpeVar2) {
        return zff.a(this.d, vhfVar, cpeVar, cpeVar2);
    }

    @Override
    public final boolean d(vhf vhfVar, Object obj, Object obj2) {
        return zff.a(this.e, vhfVar, obj, obj2);
    }

    @Override
    public final boolean e(vhf vhfVar, vcf vcfVar, vcf vcfVar2) {
        return zff.a(this.c, vhfVar, vcfVar, vcfVar2);
    }
}
