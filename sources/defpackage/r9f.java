package defpackage;
public final class r9f implements e29 {
    public final byte a;
    public final dbc b;

    public r9f(dbc dbcVar, byte b) {
        this.a = b;
        this.b = dbcVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        dbc dbcVar = this.b;
        switch (b) {
            case 0:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), qaf.y);
            case 1:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), wk7.x);
            case 2:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), lpf.y);
            case 3:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), qdf.E);
            case 4:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), jj5.E);
            case 5:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), gl2.E);
            case 6:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), khe.y);
            default:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), wk7.E);
        }
    }
}
