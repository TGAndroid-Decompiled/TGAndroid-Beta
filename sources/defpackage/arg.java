package defpackage;
public final class arg implements ssg {
    public ssg[] a;

    @Override
    public final boolean zza(Class cls) {
        for (ssg ssgVar : this.a) {
            if (ssgVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final jwg zzb(Class cls) {
        ssg[] ssgVarArr;
        String str;
        for (ssg ssgVar : this.a) {
            if (ssgVar.zza(cls)) {
                return ssgVar.zzb(cls);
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
