package defpackage;
public final class m8g implements p8g {
    public final p8g[] a;

    public m8g(p8g... p8gVarArr) {
        this.a = p8gVarArr;
    }

    @Override
    public final e9g zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            p8g p8gVar = this.a[i];
            if (p8gVar.zzc(cls)) {
                return p8gVar.zzb(cls);
            }
        }
        yid.d("No factory is available for message type: ".concat(cls.getName()));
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
