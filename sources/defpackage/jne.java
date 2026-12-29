package defpackage;
public final class jne implements ubf {
    public final byte a;
    public final ooe b;

    public jne(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ooe ooeVar = this.b;
        switch (b) {
            case 0:
                ooeVar.s1 = ((Float) obj).floatValue();
                ooeVar.C0.invalidate();
                ooeVar.f1();
                return;
            case 1:
                ooeVar.a2 = (ujd) obj;
                ooeVar.Z1 = true;
                ooeVar.v1(true);
                ooeVar.Y1 = false;
                return;
            default:
                ooeVar.g1((ki1) obj);
                return;
        }
    }
}
