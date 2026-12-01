package defpackage;
public final class ake implements kle {
    public final b2e a;
    public final kgd b;

    public ake(kgd kgdVar, b2e b2eVar) {
        smd smdVar = l8e.a;
        this.b = kgdVar;
        this.a = b2eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, uo6 uo6Var) {
        mce mceVar = (mce) obj;
        if (mceVar.zzc == roe.f) {
            mceVar.zzc = roe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(mce mceVar, mce mceVar2) {
        if (!mceVar.zzc.equals(mceVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, bc9 bc9Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int d(mce mceVar) {
        return mceVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(mce mceVar) {
        roe roeVar = mceVar.zzc;
        int i = roeVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < roeVar.a; i3++) {
                int b = m6e.b(roeVar.b[i3] >>> 3) + m6e.b(16);
                int b2 = m6e.b(24);
                int j = ((j5e) roeVar.c[i3]).j();
                i2 += (m6e.b(8) << 1) + b + psb.g(j, j, b2);
            }
            roeVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final mce zze() {
        b2e b2eVar = this.a;
        if (b2eVar instanceof mce) {
            return (mce) ((mce) b2eVar).d(4);
        }
        oae oaeVar = (oae) ((mce) b2eVar).d(5);
        boolean m = oaeVar.b.m();
        mce mceVar = oaeVar.b;
        if (!m) {
            return mceVar;
        }
        mceVar.getClass();
        ske.c.a(mceVar.getClass()).zzf(mceVar);
        mceVar.j();
        return oaeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        roe roeVar = ((mce) obj).zzc;
        if (roeVar.e) {
            roeVar.e = false;
        }
        smd smdVar = l8e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        yle.o(obj, obj2);
    }
}
