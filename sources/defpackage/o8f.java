package defpackage;
public final class o8f implements k19 {
    public final byte a;
    public final fac b;

    public o8f(fac facVar, byte b) {
        this.a = b;
        this.b = facVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        fac facVar = this.b;
        switch (b) {
            case 0:
                return facVar.a("FIREBASE_ML_SDK", new v44("json"), n9f.y);
            case 1:
                return facVar.a("FIREBASE_ML_SDK", new v44("proto"), ck7.x);
            case 2:
                return facVar.a("FIREBASE_ML_SDK", new v44("json"), iof.y);
            case 3:
                return facVar.a("FIREBASE_ML_SDK", new v44("proto"), ncf.E);
            case 4:
                return facVar.a("FIREBASE_ML_SDK", new v44("json"), pi5.E);
            case 5:
                return facVar.a("FIREBASE_ML_SDK", new v44("proto"), tk2.E);
            case 6:
                return facVar.a("FIREBASE_ML_SDK", new v44("json"), jge.y);
            default:
                return facVar.a("FIREBASE_ML_SDK", new v44("proto"), ck7.E);
        }
    }
}
