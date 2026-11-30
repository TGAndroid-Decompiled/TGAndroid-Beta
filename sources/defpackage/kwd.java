package defpackage;
public final class kwd implements cyd {
    public cyd[] a;

    @Override
    public final boolean zza(Class cls) {
        for (cyd cydVar : this.a) {
            if (cydVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final s1e zzb(Class cls) {
        cyd[] cydVarArr;
        String str;
        for (cyd cydVar : this.a) {
            if (cydVar.zza(cls)) {
                return cydVar.zzb(cls);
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
