package defpackage;
public final class l0i implements n59 {
    public final byte a;
    public final n0f b;

    public l0i(n0f n0fVar, byte b) {
        this.a = b;
        this.b = n0fVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        n0f n0fVar = this.b;
        switch (b) {
            case 0:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("json"), q7i.y);
            case 1:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("proto"), k1i.y);
            case 2:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("json"), kl2.H);
            case 3:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("proto"), egi.H);
            case 4:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("json"), g8h.y);
            case 5:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("proto"), gn7.y);
            case 6:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("json"), k4i.I);
            default:
                return n0fVar.a("FIREBASE_ML_SDK", new v64("proto"), k1i.I);
        }
    }
}
