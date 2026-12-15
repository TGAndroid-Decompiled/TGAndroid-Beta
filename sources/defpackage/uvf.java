package defpackage;
public final class uvf implements xvf {
    public final xvf[] a;

    public uvf(xvf... xvfVarArr) {
        this.a = xvfVarArr;
    }

    @Override
    public final mwf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            xvf xvfVar = this.a[i];
            if (xvfVar.zzc(cls)) {
                return xvfVar.zzb(cls);
            }
        }
        rfc.g("No factory is available for message type: ".concat(cls.getName()));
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
