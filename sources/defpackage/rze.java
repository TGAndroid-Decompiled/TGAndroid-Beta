package defpackage;
public final class rze implements b1f {
    public final she a;
    public final j5d b;

    public rze(j5d j5dVar, she sheVar) {
        qtd qtdVar = coe.a;
        this.b = j5dVar;
        this.a = sheVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, ey6 ey6Var) {
        dse dseVar = (dse) obj;
        if (dseVar.zzc == j4f.f) {
            dseVar.zzc = j4f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(dse dseVar, dse dseVar2) {
        if (!dseVar.zzc.equals(dseVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(dse dseVar) {
        return dseVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(dse dseVar) {
        j4f j4fVar = dseVar.zzc;
        int i = j4fVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < j4fVar.a; i3++) {
                int b = dme.b(j4fVar.b[i3] >>> 3) + dme.b(16);
                int b2 = dme.b(24);
                int j = ((ale) j4fVar.c[i3]).j();
                i2 += (dme.b(8) << 1) + b + mke.d(j, j, b2);
            }
            j4fVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, grd grdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final dse zze() {
        she sheVar = this.a;
        if (sheVar instanceof dse) {
            return (dse) ((dse) sheVar).d(4);
        }
        fqe fqeVar = (fqe) ((dse) sheVar).d(5);
        boolean m = fqeVar.b.m();
        dse dseVar = fqeVar.b;
        if (!m) {
            return dseVar;
        }
        dseVar.getClass();
        j0f.c.a(dseVar.getClass()).zzf(dseVar);
        dseVar.j();
        return fqeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        j4f j4fVar = ((dse) obj).zzc;
        if (j4fVar.e) {
            j4fVar.e = false;
        }
        qtd qtdVar = coe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        p1f.o(obj, obj2);
    }
}
