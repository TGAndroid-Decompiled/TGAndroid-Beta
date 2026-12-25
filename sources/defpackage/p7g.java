package defpackage;
public final class p7g implements w7g {
    public final m4g a;
    public final g8g b;

    public p7g(g8g g8gVar, r5g r5gVar, m4g m4gVar) {
        this.b = g8gVar;
        this.a = m4gVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        f8g f8gVar = ((y5g) obj).zzc;
        if (f8gVar.d) {
            f8gVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(y5g y5gVar, y5g y5gVar2) {
        this.b.getClass();
        if (!y5gVar.zzc.equals(y5gVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        x7g.o(this.b, obj, obj2);
    }

    @Override
    public final int d(y5g y5gVar) {
        this.b.getClass();
        f8g f8gVar = y5gVar.zzc;
        int i = f8gVar.c;
        if (i == -1) {
            f8gVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(y5g y5gVar) {
        this.b.getClass();
        y5gVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        yw2.u(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, mkd mkdVar) {
        yw2.u(obj);
        throw null;
    }

    @Override
    public final y5g zzc() {
        m4g m4gVar = this.a;
        if (m4gVar instanceof y5g) {
            return (y5g) ((y5g) m4gVar).h(4, null);
        }
        return ((x5g) ((y5g) m4gVar).h(5, null)).b();
    }
}
