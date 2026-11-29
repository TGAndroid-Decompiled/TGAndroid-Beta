package defpackage;
public final class v0f implements d2f {
    public d2f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (d2f d2fVar : this.a) {
            if (d2fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final s4f zzb(Class cls) {
        d2f[] d2fVarArr;
        String str;
        for (d2f d2fVar : this.a) {
            if (d2fVar.zza(cls)) {
                return d2fVar.zzb(cls);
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
