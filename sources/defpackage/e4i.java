package defpackage;
public final class e4i implements f79 {
    public final byte a;
    public final f4f b;

    public e4i(f4f f4fVar, byte b) {
        this.a = b;
        this.b = f4fVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        f4f f4fVar = this.b;
        switch (b) {
            case 0:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), jbi.y);
            case 1:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), d5i.y);
            case 2:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), ll2.H);
            case 3:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), yji.H);
            case 4:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), ach.y);
            case 5:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), lo7.y);
            case 6:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), d8i.I);
            default:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), d5i.I);
        }
    }
}
