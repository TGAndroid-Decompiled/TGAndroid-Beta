package defpackage;
public final class m2e implements e4e {
    public e4e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (e4e e4eVar : this.a) {
            if (e4eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final u7e zzb(Class cls) {
        e4e[] e4eVarArr;
        String str;
        for (e4e e4eVar : this.a) {
            if (e4eVar.zza(cls)) {
                return e4eVar.zzb(cls);
            }
        }
        String name = cls.getName();
        if (name.length() != 0) {
            str = "No factory is available for message type: ".concat(name);
        } else {
            str = new String("No factory is available for message type: ");
        }
        throw new UnsupportedOperationException(str);
    }
}
