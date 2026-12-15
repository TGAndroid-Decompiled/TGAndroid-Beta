package defpackage;
public final class n8f implements w9f {
    public w9f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (w9f w9fVar : this.a) {
            if (w9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final kcf zzb(Class cls) {
        w9f[] w9fVarArr;
        String str;
        for (w9f w9fVar : this.a) {
            if (w9fVar.zza(cls)) {
                return w9fVar.zzb(cls);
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
