package defpackage;
public final class urf implements bsf {
    public final rof a;
    public final lsf b;

    public urf(lsf lsfVar, wpf wpfVar, rof rofVar) {
        this.b = lsfVar;
        this.a = rofVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        ksf ksfVar = ((dqf) obj).zzc;
        if (ksfVar.d) {
            ksfVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(dqf dqfVar, dqf dqfVar2) {
        this.b.getClass();
        if (!dqfVar.zzc.equals(dqfVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        csf.o(this.b, obj, obj2);
    }

    @Override
    public final int d(dqf dqfVar) {
        this.b.getClass();
        ksf ksfVar = dqfVar.zzc;
        int i = ksfVar.c;
        if (i == -1) {
            ksfVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(dqf dqfVar) {
        this.b.getClass();
        dqfVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        wt2.u(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, hxd hxdVar) {
        wt2.u(obj);
        throw null;
    }

    @Override
    public final dqf zzc() {
        rof rofVar = this.a;
        if (rofVar instanceof dqf) {
            return (dqf) ((dqf) rofVar).h(4, null);
        }
        return ((cqf) ((dqf) rofVar).h(5, null)).b();
    }
}
