package defpackage;
public final class svf implements zvf {
    public final psf a;
    public final jwf b;

    public svf(jwf jwfVar, utf utfVar, psf psfVar) {
        this.b = jwfVar;
        this.a = psfVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        iwf iwfVar = ((buf) obj).zzc;
        if (iwfVar.d) {
            iwfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(buf bufVar, buf bufVar2) {
        this.b.getClass();
        if (!bufVar.zzc.equals(bufVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        awf.o(this.b, obj, obj2);
    }

    @Override
    public final int d(buf bufVar) {
        this.b.getClass();
        iwf iwfVar = bufVar.zzc;
        int i = iwfVar.c;
        if (i == -1) {
            iwfVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(buf bufVar) {
        this.b.getClass();
        bufVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        zu2.t(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, hle hleVar) {
        zu2.t(obj);
        throw null;
    }

    @Override
    public final buf zzc() {
        psf psfVar = this.a;
        if (psfVar instanceof buf) {
            return (buf) ((buf) psfVar).h(4, null);
        }
        return ((auf) ((buf) psfVar).h(5, null)).b();
    }
}
