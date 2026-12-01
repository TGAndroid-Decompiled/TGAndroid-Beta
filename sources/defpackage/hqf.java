package defpackage;
public final class hqf implements kqf {
    public final kqf[] a;

    public hqf(kqf... kqfVarArr) {
        this.a = kqfVarArr;
    }

    @Override
    public final zqf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            kqf kqfVar = this.a[i];
            if (kqfVar.zzc(cls)) {
                return kqfVar.zzb(cls);
            }
        }
        kic.f("No factory is available for message type: ".concat(cls.getName()));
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
