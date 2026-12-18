package defpackage;
public final class m6g implements t6g {
    public final j3g a;
    public final d7g b;

    public m6g(d7g d7gVar, o4g o4gVar, j3g j3gVar) {
        this.b = d7gVar;
        this.a = j3gVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        c7g c7gVar = ((v4g) obj).zzc;
        if (c7gVar.d) {
            c7gVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(v4g v4gVar, v4g v4gVar2) {
        this.b.getClass();
        if (!v4gVar.zzc.equals(v4gVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        u6g.o(this.b, obj, obj2);
    }

    @Override
    public final int d(v4g v4gVar) {
        this.b.getClass();
        c7g c7gVar = v4gVar.zzc;
        int i = c7gVar.c;
        if (i == -1) {
            c7gVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(v4g v4gVar) {
        this.b.getClass();
        v4gVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        xv2.u(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, grd grdVar) {
        xv2.u(obj);
        throw null;
    }

    @Override
    public final v4g zzc() {
        j3g j3gVar = this.a;
        if (j3gVar instanceof v4g) {
            return (v4g) ((v4g) j3gVar).h(4, null);
        }
        return ((u4g) ((v4g) j3gVar).h(5, null)).b();
    }
}
