package defpackage;
public final class d5f implements c7f {
    public final vne a;
    public final r9f b;
    public final cve c;

    public d5f(r9f r9fVar, cve cveVar, vne vneVar) {
        this.b = r9fVar;
        cveVar.getClass();
        this.c = cveVar;
        this.a = vneVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((txe) obj).zzb.e = false;
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, ald aldVar) {
        txe txeVar = (txe) obj;
        if (txeVar.zzb == v9f.f) {
            txeVar.zzb = v9f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(txe txeVar, txe txeVar2) {
        k7f.h(this.b, txeVar, txeVar2);
    }

    @Override
    public final void e(Object obj, ved vedVar) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final boolean f(txe txeVar, txe txeVar2) {
        this.b.getClass();
        if (!txeVar.zzb.equals(txeVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(txe txeVar) {
        this.b.getClass();
        return txeVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((pxe) ((txe) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        v9f v9fVar = ((txe) obj).zzb;
        int i = v9fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < v9fVar.a; i3++) {
            i2 += rte.i(3, (xse) v9fVar.c[i3]) + rte.s(2, v9fVar.b[i3] >>> 3) + (rte.t(8) << 1);
        }
        v9fVar.d = i2;
        return i2;
    }
}
