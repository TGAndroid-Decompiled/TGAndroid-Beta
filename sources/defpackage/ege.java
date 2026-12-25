package defpackage;
public final class ege implements whe {
    public whe[] a;

    @Override
    public final boolean zza(Class cls) {
        for (whe wheVar : this.a) {
            if (wheVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final nle zzb(Class cls) {
        whe[] wheVarArr;
        String str;
        for (whe wheVar : this.a) {
            if (wheVar.zza(cls)) {
                return wheVar.zzb(cls);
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
