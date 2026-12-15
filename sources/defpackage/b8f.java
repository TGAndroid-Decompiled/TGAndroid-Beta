package defpackage;
public final class b8f implements k9f {
    public k9f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (k9f k9fVar : this.a) {
            if (k9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final ybf zzb(Class cls) {
        k9f[] k9fVarArr;
        String str;
        for (k9f k9fVar : this.a) {
            if (k9fVar.zza(cls)) {
                return k9fVar.zzb(cls);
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
