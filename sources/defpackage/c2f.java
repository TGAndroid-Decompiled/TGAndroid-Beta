package defpackage;
public final class c2f implements k3f {
    public k3f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (k3f k3fVar : this.a) {
            if (k3fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final y5f zzb(Class cls) {
        k3f[] k3fVarArr;
        String str;
        for (k3f k3fVar : this.a) {
            if (k3fVar.zza(cls)) {
                return k3fVar.zzb(cls);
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
