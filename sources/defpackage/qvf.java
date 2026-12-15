package defpackage;
public final class qvf implements tvf {
    public final tvf[] a;

    public qvf(tvf... tvfVarArr) {
        this.a = tvfVarArr;
    }

    @Override
    public final iwf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            tvf tvfVar = this.a[i];
            if (tvfVar.zzc(cls)) {
                return tvfVar.zzb(cls);
            }
        }
        nfc.g("No factory is available for message type: ".concat(cls.getName()));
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
