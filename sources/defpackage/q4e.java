package defpackage;
public final class q4e implements i6e {
    public i6e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (i6e i6eVar : this.a) {
            if (i6eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final y9e zzb(Class cls) {
        i6e[] i6eVarArr;
        String str;
        for (i6e i6eVar : this.a) {
            if (i6eVar.zza(cls)) {
                return i6eVar.zzb(cls);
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
