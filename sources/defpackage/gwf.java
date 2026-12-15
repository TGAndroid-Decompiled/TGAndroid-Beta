package defpackage;
public final class gwf implements nwf {
    public final dtf a;
    public final xwf b;

    public gwf(xwf xwfVar, iuf iufVar, dtf dtfVar) {
        this.b = xwfVar;
        this.a = dtfVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        wwf wwfVar = ((puf) obj).zzc;
        if (wwfVar.d) {
            wwfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(puf pufVar, puf pufVar2) {
        this.b.getClass();
        if (!pufVar.zzc.equals(pufVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        owf.o(this.b, obj, obj2);
    }

    @Override
    public final int d(puf pufVar) {
        this.b.getClass();
        wwf wwfVar = pufVar.zzc;
        int i = wwfVar.c;
        if (i == -1) {
            wwfVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(puf pufVar) {
        this.b.getClass();
        pufVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        zu2.t(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, vle vleVar) {
        zu2.t(obj);
        throw null;
    }

    @Override
    public final puf zzc() {
        dtf dtfVar = this.a;
        if (dtfVar instanceof puf) {
            return (puf) ((puf) dtfVar).h(4, null);
        }
        return ((ouf) ((puf) dtfVar).h(5, null)).b();
    }
}
