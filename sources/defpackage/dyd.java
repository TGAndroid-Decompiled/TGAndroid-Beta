package defpackage;
public final class dyd implements vzd {
    public vzd[] a;

    @Override
    public final boolean zza(Class cls) {
        for (vzd vzdVar : this.a) {
            if (vzdVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final l3e zzb(Class cls) {
        vzd[] vzdVarArr;
        String str;
        for (vzd vzdVar : this.a) {
            if (vzdVar.zza(cls)) {
                return vzdVar.zzb(cls);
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
