package defpackage;
public final class mhf implements x79 {
    public final byte a;
    public final gic b;

    public mhf(gic gicVar, byte b) {
        this.a = b;
        this.b = gicVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        gic gicVar = this.b;
        switch (b) {
            case 0:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), lif.y);
            case 1:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.x);
            case 2:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), gxf.y);
            case 3:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), llf.E);
            case 4:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), nm5.E);
            case 5:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), bm2.E);
            case 6:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), gpe.y);
            default:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.E);
        }
    }
}
