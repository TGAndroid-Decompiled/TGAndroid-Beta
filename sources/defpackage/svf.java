package defpackage;
public final class svf implements vvf {
    public final vvf[] a;

    public svf(vvf... vvfVarArr) {
        this.a = vvfVarArr;
    }

    @Override
    public final kwf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            vvf vvfVar = this.a[i];
            if (vvfVar.zzc(cls)) {
                return vvfVar.zzb(cls);
            }
        }
        pfc.g("No factory is available for message type: ".concat(cls.getName()));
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
