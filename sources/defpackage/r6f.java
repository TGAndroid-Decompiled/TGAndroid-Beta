package defpackage;
public final class r6f implements a8f {
    public a8f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (a8f a8fVar : this.a) {
            if (a8fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final oaf zzb(Class cls) {
        a8f[] a8fVarArr;
        String str;
        for (a8f a8fVar : this.a) {
            if (a8fVar.zza(cls)) {
                return a8fVar.zzb(cls);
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
