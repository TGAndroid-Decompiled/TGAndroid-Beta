package defpackage;
public final class ctf implements ftf {
    public final ftf[] a;

    public ctf(ftf... ftfVarArr) {
        this.a = ftfVarArr;
    }

    @Override
    public final utf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ftf ftfVar = this.a[i];
            if (ftfVar.zzc(cls)) {
                return ftfVar.zzb(cls);
            }
        }
        lec.f("No factory is available for message type: ".concat(cls.getName()));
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
