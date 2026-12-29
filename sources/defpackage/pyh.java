package defpackage;
public final class pyh implements yzh {
    public yzh[] a;

    @Override
    public final boolean zza(Class cls) {
        for (yzh yzhVar : this.a) {
            if (yzhVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final n2i zzb(Class cls) {
        yzh[] yzhVarArr;
        String str;
        for (yzh yzhVar : this.a) {
            if (yzhVar.zza(cls)) {
                return yzhVar.zzb(cls);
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
