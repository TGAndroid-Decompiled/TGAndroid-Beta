package defpackage;
public final class trh implements wrh {
    public final wrh[] a;

    public trh(wrh... wrhVarArr) {
        this.a = wrhVarArr;
    }

    @Override
    public final lsh zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            wrh wrhVar = this.a[i];
            if (wrhVar.zzc(cls)) {
                return wrhVar.zzb(cls);
            }
        }
        y5f.c("No factory is available for message type: ".concat(cls.getName()));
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
