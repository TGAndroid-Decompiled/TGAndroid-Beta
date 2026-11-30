package defpackage;
public final class j0f implements r1f {
    public r1f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (r1f r1fVar : this.a) {
            if (r1fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final g4f zzb(Class cls) {
        r1f[] r1fVarArr;
        String str;
        for (r1f r1fVar : this.a) {
            if (r1fVar.zza(cls)) {
                return r1fVar.zzb(cls);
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
