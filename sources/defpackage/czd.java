package defpackage;
public final class czd implements u0e {
    public u0e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (u0e u0eVar : this.a) {
            if (u0eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final l4e zzb(Class cls) {
        u0e[] u0eVarArr;
        String str;
        for (u0e u0eVar : this.a) {
            if (u0eVar.zza(cls)) {
                return u0eVar.zzb(cls);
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
