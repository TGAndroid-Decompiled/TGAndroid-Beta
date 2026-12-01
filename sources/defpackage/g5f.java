package defpackage;
public final class g5f implements f7f {
    public final yne a;
    public final u9f b;
    public final fve c;

    public g5f(u9f u9fVar, fve fveVar, yne yneVar) {
        this.b = u9fVar;
        fveVar.getClass();
        this.c = fveVar;
        this.a = yneVar;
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
        ((wxe) obj).zzb.e = false;
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, dld dldVar) {
        wxe wxeVar = (wxe) obj;
        if (wxeVar.zzb == y9f.f) {
            wxeVar.zzb = y9f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(wxe wxeVar, wxe wxeVar2) {
        n7f.h(this.b, wxeVar, wxeVar2);
    }

    @Override
    public final void e(Object obj, yed yedVar) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override
    public final boolean f(wxe wxeVar, wxe wxeVar2) {
        this.b.getClass();
        if (!wxeVar.zzb.equals(wxeVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(wxe wxeVar) {
        this.b.getClass();
        return wxeVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((sxe) ((wxe) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        y9f y9fVar = ((wxe) obj).zzb;
        int i = y9fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < y9fVar.a; i3++) {
            i2 += ute.i(3, (ate) y9fVar.c[i3]) + ute.s(2, y9fVar.b[i3] >>> 3) + (ute.t(8) << 1);
        }
        y9fVar.d = i2;
        return i2;
    }
}
