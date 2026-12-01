package defpackage;
public final class f3f implements n4f {
    public n4f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (n4f n4fVar : this.a) {
            if (n4fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final b7f zzb(Class cls) {
        n4f[] n4fVarArr;
        String str;
        for (n4f n4fVar : this.a) {
            if (n4fVar.zza(cls)) {
                return n4fVar.zzb(cls);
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
