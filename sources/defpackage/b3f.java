package defpackage;
public final class b3f implements j4f {
    public j4f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (j4f j4fVar : this.a) {
            if (j4fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final x6f zzb(Class cls) {
        j4f[] j4fVarArr;
        String str;
        for (j4f j4fVar : this.a) {
            if (j4fVar.zza(cls)) {
                return j4fVar.zzb(cls);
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
