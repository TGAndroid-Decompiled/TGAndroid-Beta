package defpackage;
public final class ntf implements qtf {
    public final qtf[] a;

    public ntf(qtf... qtfVarArr) {
        this.a = qtfVarArr;
    }

    @Override
    public final fuf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            qtf qtfVar = this.a[i];
            if (qtfVar.zzc(cls)) {
                return qtfVar.zzb(cls);
            }
        }
        odc.f("No factory is available for message type: ".concat(cls.getName()));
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
