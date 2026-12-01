package defpackage;
public final class iqf implements lqf {
    public final lqf[] a;

    public iqf(lqf... lqfVarArr) {
        this.a = lqfVarArr;
    }

    @Override
    public final arf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lqf lqfVar = this.a[i];
            if (lqfVar.zzc(cls)) {
                return lqfVar.zzb(cls);
            }
        }
        nic.f("No factory is available for message type: ".concat(cls.getName()));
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
