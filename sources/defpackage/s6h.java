package defpackage;
public final class s6h implements q8h {
    public final kpg a;
    public final fbh b;
    public final qwg c;

    public s6h(fbh fbhVar, qwg qwgVar, kpg kpgVar) {
        this.b = fbhVar;
        qwgVar.getClass();
        this.c = qwgVar;
        this.a = kpgVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((hzg) obj).zzb.e = false;
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, tmf tmfVar) {
        hzg hzgVar = (hzg) obj;
        if (hzgVar.zzb == jbh.f) {
            hzgVar.zzb = jbh.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(hzg hzgVar, hzg hzgVar2) {
        y8h.h(this.b, hzgVar, hzgVar2);
    }

    @Override
    public final void e(Object obj, tgf tgfVar) {
        this.c.getClass();
        sw2.u(obj);
        throw null;
    }

    @Override
    public final boolean f(hzg hzgVar, hzg hzgVar2) {
        this.b.getClass();
        if (!hzgVar.zzb.equals(hzgVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(hzg hzgVar) {
        this.b.getClass();
        return hzgVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((dzg) ((hzg) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        jbh jbhVar = ((hzg) obj).zzb;
        int i = jbhVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < jbhVar.a; i3++) {
            i2 += fvg.i(3, (mug) jbhVar.c[i3]) + fvg.s(2, jbhVar.b[i3] >>> 3) + (fvg.t(8) << 1);
        }
        jbhVar.d = i2;
        return i2;
    }
}
