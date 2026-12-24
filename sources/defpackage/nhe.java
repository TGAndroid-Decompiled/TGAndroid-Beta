package defpackage;
public final class nhe implements fje {
    public fje[] a;

    @Override
    public final boolean zza(Class cls) {
        for (fje fjeVar : this.a) {
            if (fjeVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final vme zzb(Class cls) {
        fje[] fjeVarArr;
        String str;
        for (fje fjeVar : this.a) {
            if (fjeVar.zza(cls)) {
                return fjeVar.zzb(cls);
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
