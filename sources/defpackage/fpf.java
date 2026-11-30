package defpackage;
public final class fpf implements ipf {
    public final ipf[] a;

    public fpf(ipf... ipfVarArr) {
        this.a = ipfVarArr;
    }

    @Override
    public final xpf zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ipf ipfVar = this.a[i];
            if (ipfVar.zzc(cls)) {
                return ipfVar.zzb(cls);
            }
        }
        fhc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
