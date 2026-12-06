package defpackage;
public final class a8f implements z9f {
    public final sqe a;
    public final pcf b;
    public final yxe c;

    public a8f(pcf pcfVar, yxe yxeVar, sqe sqeVar) {
        this.b = pcfVar;
        yxeVar.getClass();
        this.c = yxeVar;
        this.a = sqeVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((p0f) obj).zzb.e = false;
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, ynd yndVar) {
        p0f p0fVar = (p0f) obj;
        if (p0fVar.zzb == tcf.f) {
            p0fVar.zzb = tcf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(Object obj, sg9 sg9Var) {
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override
    public final void e(p0f p0fVar, p0f p0fVar2) {
        iaf.h(this.b, p0fVar, p0fVar2);
    }

    @Override
    public final boolean f(p0f p0fVar, p0f p0fVar2) {
        this.b.getClass();
        if (!p0fVar.zzb.equals(p0fVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(p0f p0fVar) {
        this.b.getClass();
        return p0fVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((l0f) ((p0f) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        tcf tcfVar = ((p0f) obj).zzb;
        int i = tcfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < tcfVar.a; i3++) {
            i2 += nwe.i(3, (uve) tcfVar.c[i3]) + nwe.s(2, tcfVar.b[i3] >>> 3) + (nwe.t(8) << 1);
        }
        tcfVar.d = i2;
        return i2;
    }
}
