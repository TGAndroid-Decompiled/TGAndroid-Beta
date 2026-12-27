package defpackage;
public final class fsh implements msh {
    public final bph a;
    public final wsh b;

    public fsh(wsh wshVar, hqh hqhVar, bph bphVar) {
        this.b = wshVar;
        this.a = bphVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        vsh vshVar = ((oqh) obj).zzc;
        if (vshVar.d) {
            vshVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void b(Object obj, fqh fqhVar) {
        sw2.u(obj);
        throw null;
    }

    @Override
    public final boolean c(oqh oqhVar, oqh oqhVar2) {
        this.b.getClass();
        if (!oqhVar.zzc.equals(oqhVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(Object obj, Object obj2) {
        nsh.o(this.b, obj, obj2);
    }

    @Override
    public final int e(oqh oqhVar) {
        this.b.getClass();
        vsh vshVar = oqhVar.zzc;
        int i = vshVar.c;
        if (i == -1) {
            vshVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int f(oqh oqhVar) {
        this.b.getClass();
        oqhVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean g(Object obj) {
        sw2.u(obj);
        throw null;
    }

    @Override
    public final oqh zzc() {
        bph bphVar = this.a;
        if (bphVar instanceof oqh) {
            return (oqh) ((oqh) bphVar).h(4, null);
        }
        return ((nqh) ((oqh) bphVar).h(5, null)).b();
    }
}
