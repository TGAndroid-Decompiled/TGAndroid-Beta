package defpackage;
public final class akf implements jlf {
    public jlf[] a;

    @Override
    public final boolean zza(Class cls) {
        for (jlf jlfVar : this.a) {
            if (jlfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final wnf zzb(Class cls) {
        jlf[] jlfVarArr;
        String str;
        for (jlf jlfVar : this.a) {
            if (jlfVar.zza(cls)) {
                return jlfVar.zzb(cls);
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
