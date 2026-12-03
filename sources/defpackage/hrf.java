package defpackage;
public final class hrf implements krf {
    public final krf[] a;

    public hrf(krf... krfVarArr) {
        this.a = krfVarArr;
    }

    @Override
    public final zrf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            krf krfVar = this.a[i];
            if (krfVar.zzc(cls)) {
                return krfVar.zzb(cls);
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
