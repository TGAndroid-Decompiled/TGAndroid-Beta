package defpackage;
public final class d6i implements m7i {
    public m7i[] a;

    @Override
    public final boolean zza(Class cls) {
        for (m7i m7iVar : this.a) {
            if (m7iVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final bai zzb(Class cls) {
        m7i[] m7iVarArr;
        String str;
        for (m7i m7iVar : this.a) {
            if (m7iVar.zza(cls)) {
                return m7iVar.zzb(cls);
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
