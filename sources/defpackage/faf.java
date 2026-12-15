package defpackage;
public final class faf implements dcf {
    public final wse a;
    public final sef b;
    public final c0f c;

    public faf(sef sefVar, c0f c0fVar, wse wseVar) {
        this.b = sefVar;
        c0fVar.getClass();
        this.c = c0fVar;
        this.a = wseVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((t2f) obj).zzb.e = false;
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, cqd cqdVar) {
        t2f t2fVar = (t2f) obj;
        if (t2fVar.zzb == wef.f) {
            t2fVar.zzb = wef.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(t2f t2fVar, t2f t2fVar2) {
        lcf.h(this.b, t2fVar, t2fVar2);
    }

    @Override
    public final void e(Object obj, mid midVar) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override
    public final boolean f(t2f t2fVar, t2f t2fVar2) {
        this.b.getClass();
        if (!t2fVar.zzb.equals(t2fVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(t2f t2fVar) {
        this.b.getClass();
        return t2fVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((p2f) ((t2f) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        wef wefVar = ((t2f) obj).zzb;
        int i = wefVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < wefVar.a; i3++) {
            i2 += rye.i(3, (yxe) wefVar.c[i3]) + rye.s(2, wefVar.b[i3] >>> 3) + (rye.t(8) << 1);
        }
        wefVar.d = i2;
        return i2;
    }
}
