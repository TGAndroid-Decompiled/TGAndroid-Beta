package defpackage;
public final class gvf implements jvf {
    public final jvf[] a;

    public gvf(jvf... jvfVarArr) {
        this.a = jvfVarArr;
    }

    @Override
    public final yvf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            jvf jvfVar = this.a[i];
            if (jvfVar.zzc(cls)) {
                return jvfVar.zzb(cls);
            }
        }
        gfc.g("No factory is available for message type: ".concat(cls.getName()));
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
