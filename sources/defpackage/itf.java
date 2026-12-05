package defpackage;
public final class itf implements ptf {
    public final fqf a;
    public final ztf b;

    public itf(ztf ztfVar, krf krfVar, fqf fqfVar) {
        this.b = ztfVar;
        this.a = fqfVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        ytf ytfVar = ((rrf) obj).zzc;
        if (ytfVar.d) {
            ytfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(rrf rrfVar, rrf rrfVar2) {
        this.b.getClass();
        if (!rrfVar.zzc.equals(rrfVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        qtf.o(this.b, obj, obj2);
    }

    @Override
    public final int d(rrf rrfVar) {
        this.b.getClass();
        ytf ytfVar = rrfVar.zzc;
        int i = ytfVar.c;
        if (i == -1) {
            ytfVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(rrf rrfVar) {
        this.b.getClass();
        rrfVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        zt2.t(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, wyd wydVar) {
        zt2.t(obj);
        throw null;
    }

    @Override
    public final rrf zzc() {
        fqf fqfVar = this.a;
        if (fqfVar instanceof rrf) {
            return (rrf) ((rrf) fqfVar).h(4, null);
        }
        return ((qrf) ((rrf) fqfVar).h(5, null)).b();
    }
}
