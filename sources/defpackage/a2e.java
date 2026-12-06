package defpackage;
public final class a2e implements s3e {
    public s3e[] a;

    @Override
    public final boolean zza(Class cls) {
        for (s3e s3eVar : this.a) {
            if (s3eVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final i7e zzb(Class cls) {
        s3e[] s3eVarArr;
        String str;
        for (s3e s3eVar : this.a) {
            if (s3eVar.zza(cls)) {
                return s3eVar.zzb(cls);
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
