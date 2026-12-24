package defpackage;
public final class a8e implements s9e {
    public s9e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (s9e s9eVar : this.a) {
            if (s9eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final ide zzb(Class cls) {
        s9e[] s9eVarArr;
        String str;
        for (s9e s9eVar : this.a) {
            if (s9eVar.zza(cls)) {
                return s9eVar.zzb(cls);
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
