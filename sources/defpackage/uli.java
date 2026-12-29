package defpackage;
public final class uli implements xli {
    public final xli[] a;

    public uli(xli... xliVarArr) {
        this.a = xliVarArr;
    }

    @Override
    public final mmi zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            xli xliVar = this.a[i];
            if (xliVar.zzc(cls)) {
                return xliVar.zzb(cls);
            }
        }
        xwf.c("No factory is available for message type: ".concat(cls.getName()));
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
