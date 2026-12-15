package defpackage;
public final class e4e implements w5e {
    public w5e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (w5e w5eVar : this.a) {
            if (w5eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final m9e zzb(Class cls) {
        w5e[] w5eVarArr;
        String str;
        for (w5e w5eVar : this.a) {
            if (w5eVar.zza(cls)) {
                return w5eVar.zzb(cls);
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
