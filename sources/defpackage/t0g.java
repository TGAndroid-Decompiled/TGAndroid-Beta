package defpackage;
public final class t0g implements l2g {
    public l2g[] a;

    @Override
    public final boolean zza(Class cls) {
        for (l2g l2gVar : this.a) {
            if (l2gVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final c6g zzb(Class cls) {
        l2g[] l2gVarArr;
        String str;
        for (l2g l2gVar : this.a) {
            if (l2gVar.zza(cls)) {
                return l2gVar.zzb(cls);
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
