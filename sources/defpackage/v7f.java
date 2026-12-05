package defpackage;
public final class v7f implements u9f {
    public final nqe a;
    public final jcf b;
    public final uxe c;

    public v7f(jcf jcfVar, uxe uxeVar, nqe nqeVar) {
        this.b = jcfVar;
        uxeVar.getClass();
        this.c = uxeVar;
        this.a = nqeVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((l0f) obj).zzb.e = false;
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, hpe hpeVar) {
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }

    @Override
    public final void d(Object obj, byte[] bArr, int i, int i2, tnd tndVar) {
        l0f l0fVar = (l0f) obj;
        if (l0fVar.zzb == ncf.f) {
            l0fVar.zzb = ncf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void e(l0f l0fVar, l0f l0fVar2) {
        caf.h(this.b, l0fVar, l0fVar2);
    }

    @Override
    public final boolean f(l0f l0fVar, l0f l0fVar2) {
        this.b.getClass();
        if (!l0fVar.zzb.equals(l0fVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(l0f l0fVar) {
        this.b.getClass();
        return l0fVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((h0f) ((l0f) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        ncf ncfVar = ((l0f) obj).zzb;
        int i = ncfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ncfVar.a; i3++) {
            i2 += jwe.i(3, (pve) ncfVar.c[i3]) + jwe.s(2, ncfVar.b[i3] >>> 3) + (jwe.t(8) << 1);
        }
        ncfVar.d = i2;
        return i2;
    }
}
