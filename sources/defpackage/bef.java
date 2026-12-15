package defpackage;
public final class bef implements b69 {
    public final byte a;
    public final ofc b;

    public bef(ofc ofcVar, byte b) {
        this.a = b;
        this.b = ofcVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        ofc ofcVar = this.b;
        switch (b) {
            case 0:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), aff.y);
            case 1:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), in7.x);
            case 2:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), wtf.y);
            case 3:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), aif.E);
            case 4:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), am5.E);
            case 5:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), bm2.E);
            case 6:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), wle.y);
            default:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), in7.E);
        }
    }
}
