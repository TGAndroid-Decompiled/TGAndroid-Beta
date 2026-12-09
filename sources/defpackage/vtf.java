package defpackage;
public final class vtf implements ytf {
    public final ytf[] a;

    public vtf(ytf... ytfVarArr) {
        this.a = ytfVarArr;
    }

    @Override
    public final nuf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ytf ytfVar = this.a[i];
            if (ytfVar.zzc(cls)) {
                return ytfVar.zzb(cls);
            }
        }
        ffc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
