package defpackage;
public final class def implements d69 {
    public final byte a;
    public final qfc b;

    public def(qfc qfcVar, byte b) {
        this.a = b;
        this.b = qfcVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        qfc qfcVar = this.b;
        switch (b) {
            case 0:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), cff.y);
            case 1:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), kn7.x);
            case 2:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), ytf.y);
            case 3:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), cif.E);
            case 4:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), cm5.E);
            case 5:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), bm2.E);
            case 6:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), yle.y);
            default:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), kn7.E);
        }
    }
}
