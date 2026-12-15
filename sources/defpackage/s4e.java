package defpackage;
public final class s4e implements k6e {
    public k6e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (k6e k6eVar : this.a) {
            if (k6eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final aae zzb(Class cls) {
        k6e[] k6eVarArr;
        String str;
        for (k6e k6eVar : this.a) {
            if (k6eVar.zza(cls)) {
                return k6eVar.zzb(cls);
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
