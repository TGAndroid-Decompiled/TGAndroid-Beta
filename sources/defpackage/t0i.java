package defpackage;
public final class t0i implements s2i {
    public final ljh a;
    public final h5i b;
    public final rqh c;

    public t0i(h5i h5iVar, rqh rqhVar, ljh ljhVar) {
        this.b = h5iVar;
        rqhVar.getClass();
        this.c = rqhVar;
        this.a = ljhVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((ith) obj).zzb.e = false;
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, vgg vggVar) {
        ith ithVar = (ith) obj;
        if (ithVar.zzb == k5i.f) {
            ithVar.zzb = k5i.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(Object obj, whe wheVar) {
        this.c.getClass();
        eu2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(ith ithVar, ith ithVar2) {
        this.b.getClass();
        if (!ithVar.zzb.equals(ithVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final void f(ith ithVar, ith ithVar2) {
        a3i.h(this.b, ithVar, ithVar2);
    }

    @Override
    public final int g(ith ithVar) {
        this.b.getClass();
        return ithVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((eth) ((ith) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        k5i k5iVar = ((ith) obj).zzb;
        int i = k5iVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < k5iVar.a; i3++) {
            i2 += gph.i(3, (noh) k5iVar.c[i3]) + gph.s(2, k5iVar.b[i3] >>> 3) + (gph.t(8) << 1);
        }
        k5iVar.d = i2;
        return i2;
    }
}
