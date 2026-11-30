package defpackage;
public final class p7f implements k09 {
    public final byte a;
    public final d9c b;

    public p7f(d9c d9cVar, byte b) {
        this.a = b;
        this.b = d9cVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        d9c d9cVar = this.b;
        switch (b) {
            case 0:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("json"), o8f.y);
            case 1:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("proto"), cj7.x);
            case 2:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("json"), jnf.y);
            case 3:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("proto"), obf.E);
            case 4:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("json"), sh5.E);
            case 5:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("proto"), ak2.E);
            case 6:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("json"), jfe.y);
            default:
                return d9cVar.a("FIREBASE_ML_SDK", new z34("proto"), cj7.E);
        }
    }
}
