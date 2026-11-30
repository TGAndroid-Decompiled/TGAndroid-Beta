package defpackage;
public final class nnf implements qnf {
    public final qnf[] a;

    public nnf(qnf... qnfVarArr) {
        this.a = qnfVarArr;
    }

    @Override
    public final fof zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            qnf qnfVar = this.a[i];
            if (qnfVar.zzc(cls)) {
                return qnfVar.zzb(cls);
            }
        }
        n1d.c("No factory is available for message type: ".concat(cls.getName()));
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
