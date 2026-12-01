package defpackage;
public final class fzd implements x0e {
    public x0e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (x0e x0eVar : this.a) {
            if (x0eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final o4e zzb(Class cls) {
        x0e[] x0eVarArr;
        String str;
        for (x0e x0eVar : this.a) {
            if (x0eVar.zza(cls)) {
                return x0eVar.zzb(cls);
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
