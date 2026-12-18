package defpackage;
public final class ci0 implements bi0 {
    public final f2b a;

    public ci0(f2b f2bVar) {
        this.a = f2bVar;
    }

    @Override
    public final void a(sw2 sw2Var) {
        boolean c = sw2Var.c();
        f2b f2bVar = this.a;
        if (c) {
            f2bVar.j(null, f2bVar.E);
            return;
        }
        zzb zzbVar = f2bVar.u;
        if (zzbVar != null) {
            ((xa5) zzbVar.b).onConnectionFailed(sw2Var);
        }
    }
}
