package defpackage;
public final class nme implements xne {
    public final q4e a;
    public final xid b;

    public nme(xid xidVar, q4e q4eVar) {
        hpd hpdVar = zae.a;
        this.b = xidVar;
        this.a = q4eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, zp6 zp6Var) {
        afe afeVar = (afe) obj;
        if (afeVar.zzc == fre.f) {
            afeVar.zzc = fre.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(afe afeVar, afe afeVar2) {
        if (!afeVar.zzc.equals(afeVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(afe afeVar) {
        return afeVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(afe afeVar) {
        fre freVar = afeVar.zzc;
        int i = freVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < freVar.a; i3++) {
                int b = a9e.b(freVar.b[i3] >>> 3) + a9e.b(16);
                int b2 = a9e.b(24);
                int j = ((x7e) freVar.c[i3]).j();
                i2 += (a9e.b(8) << 1) + b + wub.g(j, j, b2);
            }
            freVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, wyd wydVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final afe zze() {
        q4e q4eVar = this.a;
        if (q4eVar instanceof afe) {
            return (afe) ((afe) q4eVar).d(4);
        }
        cde cdeVar = (cde) ((afe) q4eVar).d(5);
        boolean m = cdeVar.b.m();
        afe afeVar = cdeVar.b;
        if (!m) {
            return afeVar;
        }
        afeVar.getClass();
        fne.c.a(afeVar.getClass()).zzf(afeVar);
        afeVar.j();
        return cdeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        fre freVar = ((afe) obj).zzc;
        if (freVar.e) {
            freVar.e = false;
        }
        hpd hpdVar = zae.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        loe.o(obj, obj2);
    }
}
