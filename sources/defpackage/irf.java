package defpackage;
public final class irf implements lrf {
    public final lrf[] a;

    public irf(lrf... lrfVarArr) {
        this.a = lrfVarArr;
    }

    @Override
    public final asf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lrf lrfVar = this.a[i];
            if (lrfVar.zzc(cls)) {
                return lrfVar.zzb(cls);
            }
        }
        rkc.e("No factory is available for message type: ".concat(cls.getName()));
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
