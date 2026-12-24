package defpackage;
public final class f2f implements p3f {
    public final ike a;
    public final s7d b;

    public f2f(s7d s7dVar, ike ikeVar) {
        dwd dwdVar = rqe.a;
        this.b = s7dVar;
        this.a = ikeVar;
    }

    @Override
    public final void a(Object obj, vld vldVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void b(Object obj, byte[] bArr, int i, int i2, pz6 pz6Var) {
        sue sueVar = (sue) obj;
        if (sueVar.zzc == w6f.f) {
            sueVar.zzc = w6f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean c(sue sueVar, sue sueVar2) {
        if (!sueVar.zzc.equals(sueVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int d(sue sueVar) {
        return sueVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(sue sueVar) {
        w6f w6fVar = sueVar.zzc;
        int i = w6fVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < w6fVar.a; i3++) {
                int b = soe.b(w6fVar.b[i3] >>> 3) + soe.b(16);
                int b2 = soe.b(24);
                int h = ((pne) w6fVar.c[i3]).h();
                i2 += (soe.b(8) << 1) + b + ide.d(h, h, b2);
            }
            w6fVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final sue zze() {
        ike ikeVar = this.a;
        if (ikeVar instanceof sue) {
            return (sue) ((sue) ikeVar).d(4);
        }
        use useVar = (use) ((sue) ikeVar).d(5);
        boolean m = useVar.b.m();
        sue sueVar = useVar.b;
        if (!m) {
            return sueVar;
        }
        sueVar.getClass();
        x2f.c.a(sueVar.getClass()).zzf(sueVar);
        sueVar.j();
        return useVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        w6f w6fVar = ((sue) obj).zzc;
        if (w6fVar.e) {
            w6fVar.e = false;
        }
        dwd dwdVar = rqe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        d4f.o(obj, obj2);
    }
}
