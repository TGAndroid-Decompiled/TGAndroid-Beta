package defpackage;
public final class jpe implements tqe {
    public final l7e a;
    public final tld b;

    public jpe(tld tldVar, l7e l7eVar) {
        csd csdVar = ude.a;
        this.b = tldVar;
        this.a = l7eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, is6 is6Var) {
        vhe vheVar = (vhe) obj;
        if (vheVar.zzc == aue.f) {
            vheVar.zzc = aue.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(vhe vheVar, vhe vheVar2) {
        if (!vheVar.zzc.equals(vheVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(vhe vheVar) {
        return vheVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(vhe vheVar) {
        aue aueVar = vheVar.zzc;
        int i = aueVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < aueVar.a; i3++) {
                int b = vbe.b(aueVar.b[i3] >>> 3) + vbe.b(16);
                int b2 = vbe.b(24);
                int j = ((sae) aueVar.c[i3]).j();
                i2 += (vbe.b(8) << 1) + b + l4c.g(j, j, b2);
            }
            aueVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, s89 s89Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final vhe zze() {
        l7e l7eVar = this.a;
        if (l7eVar instanceof vhe) {
            return (vhe) ((vhe) l7eVar).d(4);
        }
        xfe xfeVar = (xfe) ((vhe) l7eVar).d(5);
        boolean m = xfeVar.b.m();
        vhe vheVar = xfeVar.b;
        if (!m) {
            return vheVar;
        }
        vheVar.getClass();
        bqe.c.a(vheVar.getClass()).zzf(vheVar);
        vheVar.j();
        return xfeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        aue aueVar = ((vhe) obj).zzc;
        if (aueVar.e) {
            aueVar.e = false;
        }
        csd csdVar = ude.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        hre.o(obj, obj2);
    }
}
