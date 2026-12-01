package defpackage;
public final class eqf implements hqf {
    public final hqf[] a;

    public eqf(hqf... hqfVarArr) {
        this.a = hqfVarArr;
    }

    @Override
    public final wqf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            hqf hqfVar = this.a[i];
            if (hqfVar.zzc(cls)) {
                return hqfVar.zzb(cls);
            }
        }
        hic.f("No factory is available for message type: ".concat(cls.getName()));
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
