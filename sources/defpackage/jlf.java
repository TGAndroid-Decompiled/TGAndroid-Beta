package defpackage;
public final class jlf implements smf {
    public smf[] a;

    @Override
    public final boolean zza(Class cls) {
        for (smf smfVar : this.a) {
            if (smfVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final fpf zzb(Class cls) {
        smf[] smfVarArr;
        String str;
        for (smf smfVar : this.a) {
            if (smfVar.zza(cls)) {
                return smfVar.zzb(cls);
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
