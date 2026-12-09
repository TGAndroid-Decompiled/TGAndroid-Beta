package defpackage;
public final class v8f implements taf {
    public final lre a;
    public final idf b;
    public final sye c;

    public v8f(idf idfVar, sye syeVar, lre lreVar) {
        this.b = idfVar;
        syeVar.getClass();
        this.c = syeVar;
        this.a = lreVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((j1f) obj).zzb.e = false;
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, zxe zxeVar) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override
    public final void d(Object obj, byte[] bArr, int i, int i2, rod rodVar) {
        j1f j1fVar = (j1f) obj;
        if (j1fVar.zzb == mdf.f) {
            j1fVar.zzb = mdf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void e(j1f j1fVar, j1f j1fVar2) {
        bbf.h(this.b, j1fVar, j1fVar2);
    }

    @Override
    public final boolean f(j1f j1fVar, j1f j1fVar2) {
        this.b.getClass();
        if (!j1fVar.zzb.equals(j1fVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(j1f j1fVar) {
        this.b.getClass();
        return j1fVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((f1f) ((j1f) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        mdf mdfVar = ((j1f) obj).zzb;
        int i = mdfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < mdfVar.a; i3++) {
            i2 += gxe.i(3, (nwe) mdfVar.c[i3]) + gxe.s(2, mdfVar.b[i3] >>> 3) + (gxe.t(8) << 1);
        }
        mdfVar.d = i2;
        return i2;
    }
}
