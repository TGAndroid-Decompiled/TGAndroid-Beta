package defpackage;
public final class j6f implements kz8 {
    public final byte a;
    public final g8c b;

    public j6f(g8c g8cVar, byte b) {
        this.a = b;
        this.b = g8cVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        g8c g8cVar = this.b;
        switch (b) {
            case 0:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("json"), i7f.y);
            case 1:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("proto"), vi7.x);
            case 2:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("json"), dmf.y);
            case 3:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("proto"), iaf.E);
            case 4:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("json"), jh5.E);
            case 5:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("proto"), yk2.E);
            case 6:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("json"), dee.y);
            default:
                return g8cVar.a("FIREBASE_ML_SDK", new s44("proto"), vi7.E);
        }
    }
}
