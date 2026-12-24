package defpackage;
public final class aef implements zff {
    public final swe a;
    public final oif b;
    public final y3f c;

    public aef(oif oifVar, y3f y3fVar, swe sweVar) {
        this.b = oifVar;
        y3fVar.getClass();
        this.c = y3fVar;
        this.a = sweVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((p6f) obj).zzb.e = false;
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, ytd ytdVar) {
        p6f p6fVar = (p6f) obj;
        if (p6fVar.zzb == sif.f) {
            p6fVar.zzb = sif.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(p6f p6fVar, p6f p6fVar2) {
        hgf.h(this.b, p6fVar, p6fVar2);
    }

    @Override
    public final boolean e(p6f p6fVar, p6f p6fVar2) {
        this.b.getClass();
        if (!p6fVar.zzb.equals(p6fVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(p6f p6fVar) {
        this.b.getClass();
        return p6fVar.zzb.hashCode();
    }

    @Override
    public final void g(Object obj, dgd dgdVar) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final Object zza() {
        return ((l6f) ((p6f) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        sif sifVar = ((p6f) obj).zzb;
        int i = sifVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sifVar.a; i3++) {
            i2 += n2f.i(3, (u1f) sifVar.c[i3]) + n2f.s(2, sifVar.b[i3] >>> 3) + (n2f.t(8) << 1);
        }
        sifVar.d = i2;
        return i2;
    }
}
