package defpackage;
public final class fti implements iti {
    public final iti[] a;

    public fti(iti... itiVarArr) {
        this.a = itiVarArr;
    }

    @Override
    public final xti zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            iti itiVar = this.a[i];
            if (itiVar.zzc(cls)) {
                return itiVar.zzb(cls);
            }
        }
        w7g.c("No factory is available for message type: ".concat(cls.getName()));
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
