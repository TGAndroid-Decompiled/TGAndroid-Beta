package defpackage;
public final class j2h implements b4h {
    public b4h[] a;

    @Override
    public final boolean zza(Class cls) {
        for (b4h b4hVar : this.a) {
            if (b4hVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final r7h zzb(Class cls) {
        b4h[] b4hVarArr;
        String str;
        for (b4h b4hVar : this.a) {
            if (b4hVar.zza(cls)) {
                return b4hVar.zzb(cls);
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
