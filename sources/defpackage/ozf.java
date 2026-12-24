package defpackage;
public final class ozf implements vzf {
    public final lwf a;
    public final f0g b;

    public ozf(f0g f0gVar, qxf qxfVar, lwf lwfVar) {
        this.b = f0gVar;
        this.a = lwfVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        e0g e0gVar = ((xxf) obj).zzc;
        if (e0gVar.d) {
            e0gVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(xxf xxfVar, xxf xxfVar2) {
        this.b.getClass();
        if (!xxfVar.zzc.equals(xxfVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        wzf.o(this.b, obj, obj2);
    }

    @Override
    public final int d(xxf xxfVar) {
        this.b.getClass();
        e0g e0gVar = xxfVar.zzc;
        int i = e0gVar.c;
        if (i == -1) {
            e0gVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(xxf xxfVar) {
        this.b.getClass();
        xxfVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        xu2.t(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, yfe yfeVar) {
        xu2.t(obj);
        throw null;
    }

    @Override
    public final xxf zzc() {
        lwf lwfVar = this.a;
        if (lwfVar instanceof xxf) {
            return (xxf) ((xxf) lwfVar).h(4, null);
        }
        return ((wxf) ((xxf) lwfVar).h(5, null)).b();
    }
}
