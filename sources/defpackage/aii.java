package defpackage;
public final class aii implements dii {
    public final dii[] a;

    public aii(dii... diiVarArr) {
        this.a = diiVarArr;
    }

    @Override
    public final sii zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            dii diiVar = this.a[i];
            if (diiVar.zzc(cls)) {
                return diiVar.zzb(cls);
            }
        }
        qwf.c("No factory is available for message type: ".concat(cls.getName()));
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
