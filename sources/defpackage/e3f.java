package defpackage;
public final class e3f implements m4f {
    public m4f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (m4f m4fVar : this.a) {
            if (m4fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final a7f zzb(Class cls) {
        m4f[] m4fVarArr;
        String str;
        for (m4f m4fVar : this.a) {
            if (m4fVar.zza(cls)) {
                return m4fVar.zzb(cls);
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
