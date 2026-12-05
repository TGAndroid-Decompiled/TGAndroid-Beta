package defpackage;
public final class gbf implements m39 {
    public final byte a;
    public final scc b;

    public gbf(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), fcf.y);
            case 1:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), il7.x);
            case 2:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), arf.y);
            case 3:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), fff.E);
            case 4:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), tj5.E);
            case 5:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), gl2.E);
            case 6:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), aje.y);
            default:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), il7.E);
        }
    }
}
