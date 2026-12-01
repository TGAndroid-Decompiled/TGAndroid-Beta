package defpackage;
public final class h5f implements g7f {
    public final zne a;
    public final v9f b;
    public final gve c;

    public h5f(v9f v9fVar, gve gveVar, zne zneVar) {
        this.b = v9fVar;
        gveVar.getClass();
        this.c = gveVar;
        this.a = zneVar;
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
        ((xxe) obj).zzb.e = false;
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, eld eldVar) {
        xxe xxeVar = (xxe) obj;
        if (xxeVar.zzb == z9f.f) {
            xxeVar.zzb = z9f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(xxe xxeVar, xxe xxeVar2) {
        o7f.h(this.b, xxeVar, xxeVar2);
    }

    @Override
    public final void e(Object obj, zed zedVar) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final boolean f(xxe xxeVar, xxe xxeVar2) {
        this.b.getClass();
        if (!xxeVar.zzb.equals(xxeVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(xxe xxeVar) {
        this.b.getClass();
        return xxeVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((txe) ((xxe) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        z9f z9fVar = ((xxe) obj).zzb;
        int i = z9fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < z9fVar.a; i3++) {
            i2 += vte.i(3, (bte) z9fVar.c[i3]) + vte.s(2, z9fVar.b[i3] >>> 3) + (vte.t(8) << 1);
        }
        z9fVar.d = i2;
        return i2;
    }
}
