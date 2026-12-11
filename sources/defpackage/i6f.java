package defpackage;
public final class i6f implements r7f {
    public r7f[] a;

    @Override
    public final boolean zza(Class cls) {
        for (r7f r7fVar : this.a) {
            if (r7fVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final faf zzb(Class cls) {
        r7f[] r7fVarArr;
        String str;
        for (r7f r7fVar : this.a) {
            if (r7fVar.zza(cls)) {
                return r7fVar.zzb(cls);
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
