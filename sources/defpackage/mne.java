package defpackage;
public final class mne implements woe {
    public final o5e a;
    public final wjd b;

    public mne(wjd wjdVar, o5e o5eVar) {
        fqd fqdVar = xbe.a;
        this.b = wjdVar;
        this.a = o5eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, mr6 mr6Var) {
        yfe yfeVar = (yfe) obj;
        if (yfeVar.zzc == dse.f) {
            yfeVar.zzc = dse.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void b(Object obj, ehd ehdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean c(yfe yfeVar, yfe yfeVar2) {
        if (!yfeVar.zzc.equals(yfeVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int d(yfe yfeVar) {
        return yfeVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(yfe yfeVar) {
        dse dseVar = yfeVar.zzc;
        int i = dseVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < dseVar.a; i3++) {
                int b = y9e.b(dseVar.b[i3] >>> 3) + y9e.b(16);
                int b2 = y9e.b(24);
                int j = ((v8e) dseVar.c[i3]).j();
                i2 += (y9e.b(8) << 1) + b + kwb.g(j, j, b2);
            }
            dseVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final yfe zze() {
        o5e o5eVar = this.a;
        if (o5eVar instanceof yfe) {
            return (yfe) ((yfe) o5eVar).d(4);
        }
        aee aeeVar = (aee) ((yfe) o5eVar).d(5);
        boolean m = aeeVar.b.m();
        yfe yfeVar = aeeVar.b;
        if (!m) {
            return yfeVar;
        }
        yfeVar.getClass();
        eoe.c.a(yfeVar.getClass()).zzf(yfeVar);
        yfeVar.j();
        return aeeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        dse dseVar = ((yfe) obj).zzc;
        if (dseVar.e) {
            dseVar.e = false;
        }
        fqd fqdVar = xbe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        kpe.o(obj, obj2);
    }
}
