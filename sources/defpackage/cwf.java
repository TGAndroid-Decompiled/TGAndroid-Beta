package defpackage;
public final class cwf implements jwf {
    public final zsf a;
    public final twf b;

    public cwf(twf twfVar, euf eufVar, zsf zsfVar) {
        this.b = twfVar;
        this.a = zsfVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        swf swfVar = ((luf) obj).zzc;
        if (swfVar.d) {
            swfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(luf lufVar, luf lufVar2) {
        this.b.getClass();
        if (!lufVar.zzc.equals(lufVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        kwf.o(this.b, obj, obj2);
    }

    @Override
    public final int d(luf lufVar) {
        this.b.getClass();
        swf swfVar = lufVar.zzc;
        int i = swfVar.c;
        if (i == -1) {
            swfVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(luf lufVar) {
        this.b.getClass();
        lufVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        zu2.t(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, rle rleVar) {
        zu2.t(obj);
        throw null;
    }

    @Override
    public final luf zzc() {
        zsf zsfVar = this.a;
        if (zsfVar instanceof luf) {
            return (luf) ((luf) zsfVar).h(4, null);
        }
        return ((kuf) ((luf) zsfVar).h(5, null)).b();
    }
}
