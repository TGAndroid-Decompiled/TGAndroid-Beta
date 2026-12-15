package defpackage;
public final class p8f implements y9f {
    public y9f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (y9f y9fVar : this.a) {
            if (y9fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final mcf zzb(Class cls) {
        y9f[] y9fVarArr;
        String str;
        for (y9f y9fVar : this.a) {
            if (y9fVar.zza(cls)) {
                return y9fVar.zzb(cls);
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
