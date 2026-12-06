package defpackage;
public final class mbf implements v39 {
    public final byte a;
    public final ycc b;

    public mbf(ycc yccVar, byte b) {
        this.a = b;
        this.b = yccVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        ycc yccVar = this.b;
        switch (b) {
            case 0:
                return yccVar.a("FIREBASE_ML_SDK", new v54("json"), lcf.y);
            case 1:
                return yccVar.a("FIREBASE_ML_SDK", new v54("proto"), ol7.x);
            case 2:
                return yccVar.a("FIREBASE_ML_SDK", new v54("json"), grf.y);
            case 3:
                return yccVar.a("FIREBASE_ML_SDK", new v54("proto"), lff.E);
            case 4:
                return yccVar.a("FIREBASE_ML_SDK", new v54("json"), zj5.E);
            case 5:
                return yccVar.a("FIREBASE_ML_SDK", new v54("proto"), ll2.E);
            case 6:
                return yccVar.a("FIREBASE_ML_SDK", new v54("json"), fje.y);
            default:
                return yccVar.a("FIREBASE_ML_SDK", new v54("proto"), ol7.E);
        }
    }
}
