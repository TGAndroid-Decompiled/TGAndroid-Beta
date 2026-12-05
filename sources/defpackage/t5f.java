package defpackage;
public final class t5f implements b7f {
    public b7f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (b7f b7fVar : this.a) {
            if (b7fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final p9f zzb(Class cls) {
        b7f[] b7fVarArr;
        String str;
        for (b7f b7fVar : this.a) {
            if (b7fVar.zza(cls)) {
                return b7fVar.zzb(cls);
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
