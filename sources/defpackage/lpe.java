package defpackage;
public final class lpe implements vqe {
    public final n7e a;
    public final vld b;

    public lpe(vld vldVar, n7e n7eVar) {
        esd esdVar = wde.a;
        this.b = vldVar;
        this.a = n7eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, ks6 ks6Var) {
        xhe xheVar = (xhe) obj;
        if (xheVar.zzc == cue.f) {
            xheVar.zzc = cue.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(xhe xheVar, xhe xheVar2) {
        if (!xheVar.zzc.equals(xheVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(xhe xheVar) {
        return xheVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(xhe xheVar) {
        cue cueVar = xheVar.zzc;
        int i = cueVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < cueVar.a; i3++) {
                int b = xbe.b(cueVar.b[i3] >>> 3) + xbe.b(16);
                int b2 = xbe.b(24);
                int j = ((uae) cueVar.c[i3]).j();
                i2 += (xbe.b(8) << 1) + b + n4c.g(j, j, b2);
            }
            cueVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, u89 u89Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final xhe zze() {
        n7e n7eVar = this.a;
        if (n7eVar instanceof xhe) {
            return (xhe) ((xhe) n7eVar).d(4);
        }
        zfe zfeVar = (zfe) ((xhe) n7eVar).d(5);
        boolean m = zfeVar.b.m();
        xhe xheVar = zfeVar.b;
        if (!m) {
            return xheVar;
        }
        xheVar.getClass();
        dqe.c.a(xheVar.getClass()).zzf(xheVar);
        xheVar.j();
        return zfeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        cue cueVar = ((xhe) obj).zzc;
        if (cueVar.e) {
            cueVar.e = false;
        }
        esd esdVar = wde.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        jre.o(obj, obj2);
    }
}
