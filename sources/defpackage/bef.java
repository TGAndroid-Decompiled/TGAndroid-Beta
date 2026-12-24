package defpackage;
public final class bef implements agf {
    public final swe a;
    public final pif b;
    public final z3f c;

    public bef(pif pifVar, z3f z3fVar, swe sweVar) {
        this.b = pifVar;
        z3fVar.getClass();
        this.c = z3fVar;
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
        ((q6f) obj).zzb.e = false;
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, ytd ytdVar) {
        q6f q6fVar = (q6f) obj;
        if (q6fVar.zzb == tif.f) {
            q6fVar.zzb = tif.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(q6f q6fVar, q6f q6fVar2) {
        igf.h(this.b, q6fVar, q6fVar2);
    }

    @Override
    public final boolean e(q6f q6fVar, q6f q6fVar2) {
        this.b.getClass();
        if (!q6fVar.zzb.equals(q6fVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(q6f q6fVar) {
        this.b.getClass();
        return q6fVar.zzb.hashCode();
    }

    @Override
    public final void g(Object obj, dgd dgdVar) {
        this.c.getClass();
        xu2.t(obj);
        throw null;
    }

    @Override
    public final Object zza() {
        return ((m6f) ((q6f) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        tif tifVar = ((q6f) obj).zzb;
        int i = tifVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < tifVar.a; i3++) {
            i2 += n2f.i(3, (u1f) tifVar.c[i3]) + n2f.s(2, tifVar.b[i3] >>> 3) + (n2f.t(8) << 1);
        }
        tifVar.d = i2;
        return i2;
    }
}
