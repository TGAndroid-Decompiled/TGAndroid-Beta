package defpackage;
public final class dmf implements bof {
    public final v4f a;
    public final qqf b;
    public final bcf c;

    public dmf(qqf qqfVar, bcf bcfVar, v4f v4fVar) {
        this.b = qqfVar;
        bcfVar.getClass();
        this.c = bcfVar;
        this.a = v4fVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((sef) obj).zzb.e = false;
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, d2e d2eVar) {
        sef sefVar = (sef) obj;
        if (sefVar.zzb == uqf.f) {
            sefVar.zzb = uqf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(Object obj, yce yceVar) {
        this.c.getClass();
        yw2.u(obj);
        throw null;
    }

    @Override
    public final void e(sef sefVar, sef sefVar2) {
        jof.h(this.b, sefVar, sefVar2);
    }

    @Override
    public final boolean f(sef sefVar, sef sefVar2) {
        this.b.getClass();
        if (!sefVar.zzb.equals(sefVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(sef sefVar) {
        this.b.getClass();
        return sefVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((oef) ((sef) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        uqf uqfVar = ((sef) obj).zzb;
        int i = uqfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < uqfVar.a; i3++) {
            i2 += qaf.i(3, (x9f) uqfVar.c[i3]) + qaf.s(2, uqfVar.b[i3] >>> 3) + (qaf.t(8) << 1);
        }
        uqfVar.d = i2;
        return i2;
    }
}
