package defpackage;
public final class rti implements yti {
    public final oqi a;
    public final iui b;

    public rti(iui iuiVar, tri triVar, oqi oqiVar) {
        this.b = iuiVar;
        this.a = oqiVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        hui huiVar = ((asi) obj).zzc;
        if (huiVar.d) {
            huiVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(asi asiVar, asi asiVar2) {
        this.b.getClass();
        if (!asiVar.zzc.equals(asiVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        zti.o(this.b, obj, obj2);
    }

    @Override
    public final void d(Object obj, w6b w6bVar) {
        os2.u(obj);
        throw null;
    }

    @Override
    public final int e(asi asiVar) {
        this.b.getClass();
        hui huiVar = asiVar.zzc;
        int i = huiVar.c;
        if (i == -1) {
            huiVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int f(asi asiVar) {
        this.b.getClass();
        asiVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean g(Object obj) {
        os2.u(obj);
        throw null;
    }

    @Override
    public final asi zzc() {
        oqi oqiVar = this.a;
        if (oqiVar instanceof asi) {
            return (asi) ((asi) oqiVar).h(4, null);
        }
        return ((zri) ((asi) oqiVar).h(5, null)).b();
    }
}
