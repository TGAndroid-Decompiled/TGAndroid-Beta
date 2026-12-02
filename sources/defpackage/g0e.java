package defpackage;
public final class g0e implements y1e {
    public y1e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (y1e y1eVar : this.a) {
            if (y1eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final o5e zzb(Class cls) {
        y1e[] y1eVarArr;
        String str;
        for (y1e y1eVar : this.a) {
            if (y1eVar.zza(cls)) {
                return y1eVar.zzb(cls);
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
