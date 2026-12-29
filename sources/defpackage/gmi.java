package defpackage;
public final class gmi implements nmi {
    public final dji a;
    public final xmi b;

    public gmi(xmi xmiVar, iki ikiVar, dji djiVar) {
        this.b = xmiVar;
        this.a = djiVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        wmi wmiVar = ((pki) obj).zzc;
        if (wmiVar.d) {
            wmiVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(pki pkiVar, pki pkiVar2) {
        this.b.getClass();
        if (!pkiVar.zzc.equals(pkiVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        omi.o(this.b, obj, obj2);
    }

    @Override
    public final void d(Object obj, ovf ovfVar) {
        eu2.u(obj);
        throw null;
    }

    @Override
    public final int e(pki pkiVar) {
        this.b.getClass();
        wmi wmiVar = pkiVar.zzc;
        int i = wmiVar.c;
        if (i == -1) {
            wmiVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int f(pki pkiVar) {
        this.b.getClass();
        pkiVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean g(Object obj) {
        eu2.u(obj);
        throw null;
    }

    @Override
    public final pki zzc() {
        dji djiVar = this.a;
        if (djiVar instanceof pki) {
            return (pki) ((pki) djiVar).h(4, null);
        }
        return ((oki) ((pki) djiVar).h(5, null)).b();
    }
}
