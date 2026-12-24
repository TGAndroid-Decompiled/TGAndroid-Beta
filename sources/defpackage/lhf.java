package defpackage;
public final class lhf implements x79 {
    public final byte a;
    public final fic b;

    public lhf(fic ficVar, byte b) {
        this.a = b;
        this.b = ficVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        fic ficVar = this.b;
        switch (b) {
            case 0:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), kif.y);
            case 1:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.x);
            case 2:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), gxf.y);
            case 3:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), klf.E);
            case 4:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), nm5.E);
            case 5:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), bm2.E);
            case 6:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), gpe.y);
            default:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.E);
        }
    }
}
