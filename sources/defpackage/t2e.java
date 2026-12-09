package defpackage;
public final class t2e implements l4e {
    public l4e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (l4e l4eVar : this.a) {
            if (l4eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final b8e zzb(Class cls) {
        l4e[] l4eVarArr;
        String str;
        for (l4e l4eVar : this.a) {
            if (l4eVar.zza(cls)) {
                return l4eVar.zzb(cls);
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
