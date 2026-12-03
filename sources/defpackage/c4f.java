package defpackage;
public final class c4f implements k5f {
    public k5f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (k5f k5fVar : this.a) {
            if (k5fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final z7f zzb(Class cls) {
        k5f[] k5fVarArr;
        String str;
        for (k5f k5fVar : this.a) {
            if (k5fVar.zza(cls)) {
                return k5fVar.zzb(cls);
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
