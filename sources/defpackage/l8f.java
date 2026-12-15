package defpackage;
public final class l8f implements u9f {
    public u9f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (u9f u9fVar : this.a) {
            if (u9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final icf zzb(Class cls) {
        u9f[] u9fVarArr;
        String str;
        for (u9f u9fVar : this.a) {
            if (u9fVar.zza(cls)) {
                return u9fVar.zzb(cls);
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
