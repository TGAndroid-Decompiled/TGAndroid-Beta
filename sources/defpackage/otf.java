package defpackage;
public final class otf implements vtf {
    public final lqf a;
    public final fuf b;

    public otf(fuf fufVar, qrf qrfVar, lqf lqfVar) {
        this.b = fufVar;
        this.a = lqfVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        euf eufVar = ((xrf) obj).zzc;
        if (eufVar.d) {
            eufVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(xrf xrfVar, xrf xrfVar2) {
        this.b.getClass();
        if (!xrfVar.zzc.equals(xrfVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, crd crdVar) {
        gu2.t(obj);
        throw null;
    }

    @Override
    public final void d(Object obj, Object obj2) {
        wtf.o(this.b, obj, obj2);
    }

    @Override
    public final int e(xrf xrfVar) {
        this.b.getClass();
        euf eufVar = xrfVar.zzc;
        int i = eufVar.c;
        if (i == -1) {
            eufVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int f(xrf xrfVar) {
        this.b.getClass();
        xrfVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean g(Object obj) {
        gu2.t(obj);
        throw null;
    }

    @Override
    public final xrf zzc() {
        lqf lqfVar = this.a;
        if (lqfVar instanceof xrf) {
            return (xrf) ((xrf) lqfVar).h(4, null);
        }
        return ((wrf) ((xrf) lqfVar).h(5, null)).b();
    }
}
