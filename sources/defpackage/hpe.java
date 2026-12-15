package defpackage;
public final class hpe implements rqe {
    public final j7e a;
    public final rld b;

    public hpe(rld rldVar, j7e j7eVar) {
        asd asdVar = sde.a;
        this.b = rldVar;
        this.a = j7eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, hs6 hs6Var) {
        the theVar = (the) obj;
        if (theVar.zzc == yte.f) {
            theVar.zzc = yte.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(the theVar, the theVar2) {
        if (!theVar.zzc.equals(theVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(the theVar) {
        return theVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(the theVar) {
        yte yteVar = theVar.zzc;
        int i = yteVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < yteVar.a; i3++) {
                int b = tbe.b(yteVar.b[i3] >>> 3) + tbe.b(16);
                int b2 = tbe.b(24);
                int j = ((qae) yteVar.c[i3]).j();
                i2 += (tbe.b(8) << 1) + b + j4c.g(j, j, b2);
            }
            yteVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, r89 r89Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final the zze() {
        j7e j7eVar = this.a;
        if (j7eVar instanceof the) {
            return (the) ((the) j7eVar).d(4);
        }
        vfe vfeVar = (vfe) ((the) j7eVar).d(5);
        boolean m = vfeVar.b.m();
        the theVar = vfeVar.b;
        if (!m) {
            return theVar;
        }
        theVar.getClass();
        zpe.c.a(theVar.getClass()).zzf(theVar);
        theVar.j();
        return vfeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        yte yteVar = ((the) obj).zzc;
        if (yteVar.e) {
            yteVar.e = false;
        }
        asd asdVar = sde.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        fre.o(obj, obj2);
    }
}
