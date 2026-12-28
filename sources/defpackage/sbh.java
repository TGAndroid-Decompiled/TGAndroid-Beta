package defpackage;
public final class sbh implements cdh {
    public final vtg a;
    public final mhf b;

    public sbh(mhf mhfVar, vtg vtgVar) {
        w9f w9fVar = f0h.a;
        this.b = mhfVar;
        this.a = vtgVar;
    }

    @Override
    public final void a(Object obj, vrf vrfVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void b(Object obj, byte[] bArr, int i, int i2, js6 js6Var) {
        g4h g4hVar = (g4h) obj;
        if (g4hVar.zzc == jgh.f) {
            g4hVar.zzc = jgh.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean c(g4h g4hVar, g4h g4hVar2) {
        if (!g4hVar.zzc.equals(g4hVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int d(g4h g4hVar) {
        return g4hVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(g4h g4hVar) {
        jgh jghVar = g4hVar.zzc;
        int i = jghVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < jghVar.a; i3++) {
                int b = gyg.b(jghVar.b[i3] >>> 3) + gyg.b(16);
                int b2 = gyg.b(24);
                int h = ((dxg) jghVar.c[i3]).h();
                i2 += (gyg.b(8) << 1) + b + fhg.d(h, h, b2);
            }
            jghVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final g4h zze() {
        vtg vtgVar = this.a;
        if (vtgVar instanceof g4h) {
            return (g4h) ((g4h) vtgVar).d(4);
        }
        i2h i2hVar = (i2h) ((g4h) vtgVar).d(5);
        boolean m = i2hVar.b.m();
        g4h g4hVar = i2hVar.b;
        if (!m) {
            return g4hVar;
        }
        g4hVar.getClass();
        kch.c.a(g4hVar.getClass()).zzf(g4hVar);
        g4hVar.j();
        return i2hVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        jgh jghVar = ((g4h) obj).zzc;
        if (jghVar.e) {
            jghVar.e = false;
        }
        w9f w9fVar = f0h.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        qdh.o(obj, obj2);
    }
}
