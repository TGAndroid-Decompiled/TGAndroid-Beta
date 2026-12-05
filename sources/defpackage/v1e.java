package defpackage;
public final class v1e implements n3e {
    public n3e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (n3e n3eVar : this.a) {
            if (n3eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final d7e zzb(Class cls) {
        n3e[] n3eVarArr;
        String str;
        for (n3e n3eVar : this.a) {
            if (n3eVar.zza(cls)) {
                return n3eVar.zzb(cls);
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
