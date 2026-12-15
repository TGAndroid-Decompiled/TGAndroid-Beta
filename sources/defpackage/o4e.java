package defpackage;
public final class o4e implements g6e {
    public g6e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (g6e g6eVar : this.a) {
            if (g6eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final w9e zzb(Class cls) {
        g6e[] g6eVarArr;
        String str;
        for (g6e g6eVar : this.a) {
            if (g6eVar.zza(cls)) {
                return g6eVar.zzb(cls);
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
