package defpackage;
public final class p4h implements y5h {
    public y5h[] a;

    @Override
    public final boolean zza(Class cls) {
        for (y5h y5hVar : this.a) {
            if (y5hVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final m8h zzb(Class cls) {
        y5h[] y5hVarArr;
        String str;
        for (y5h y5hVar : this.a) {
            if (y5hVar.zza(cls)) {
                return y5hVar.zzb(cls);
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
