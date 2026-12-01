package defpackage;
public final class gzd implements y0e {
    public y0e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (y0e y0eVar : this.a) {
            if (y0eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final p4e zzb(Class cls) {
        y0e[] y0eVarArr;
        String str;
        for (y0e y0eVar : this.a) {
            if (y0eVar.zza(cls)) {
                return y0eVar.zzb(cls);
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
