package defpackage;
public final class f0e implements x1e {
    public x1e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (x1e x1eVar : this.a) {
            if (x1eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final n5e zzb(Class cls) {
        x1e[] x1eVarArr;
        String str;
        for (x1e x1eVar : this.a) {
            if (x1eVar.zza(cls)) {
                return x1eVar.zzb(cls);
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
