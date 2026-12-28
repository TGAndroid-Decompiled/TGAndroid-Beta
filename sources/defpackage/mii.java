package defpackage;
public final class mii implements tii {
    public final jfi a;
    public final dji b;

    public mii(dji djiVar, ogi ogiVar, jfi jfiVar) {
        this.b = djiVar;
        this.a = jfiVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        cji cjiVar = ((vgi) obj).zzc;
        if (cjiVar.d) {
            cjiVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(vgi vgiVar, vgi vgiVar2) {
        this.b.getClass();
        if (!vgiVar.zzc.equals(vgiVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        uii.o(this.b, obj, obj2);
    }

    @Override
    public final void d(Object obj, vrf vrfVar) {
        du2.u(obj);
        throw null;
    }

    @Override
    public final int e(vgi vgiVar) {
        this.b.getClass();
        cji cjiVar = vgiVar.zzc;
        int i = cjiVar.c;
        if (i == -1) {
            cjiVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int f(vgi vgiVar) {
        this.b.getClass();
        vgiVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean g(Object obj) {
        du2.u(obj);
        throw null;
    }

    @Override
    public final vgi zzc() {
        jfi jfiVar = this.a;
        if (jfiVar instanceof vgi) {
            return (vgi) ((vgi) jfiVar).h(4, null);
        }
        return ((ugi) ((vgi) jfiVar).h(5, null)).b();
    }
}
