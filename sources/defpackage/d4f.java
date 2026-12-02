package defpackage;
public final class d4f implements l5f {
    public l5f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (l5f l5fVar : this.a) {
            if (l5fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final a8f zzb(Class cls) {
        l5f[] l5fVarArr;
        String str;
        for (l5f l5fVar : this.a) {
            if (l5fVar.zza(cls)) {
                return l5fVar.zzb(cls);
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
