package defpackage;
public final class opf implements od9 {
    public final byte a;
    public final dpc b;

    public opf(dpc dpcVar, byte b) {
        this.a = b;
        this.b = dpcVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        dpc dpcVar = this.b;
        switch (b) {
            case 0:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), twf.y);
            case 1:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), mqf.y);
            case 2:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), fo2.H);
            case 3:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), h5g.H);
            case 4:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), jxe.y);
            case 5:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), zt7.y);
            case 6:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), ntf.I);
            default:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), mqf.I);
        }
    }
}
