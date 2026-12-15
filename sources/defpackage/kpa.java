package defpackage;
public final class kpa implements cnc {
    public final byte a;
    public final tsa b;

    public kpa(tsa tsaVar, byte b) {
        this.a = b;
        this.b = tsaVar;
    }

    @Override
    public final void a(Object obj) {
        wy9 wy9Var;
        byte b = this.a;
        tsa tsaVar = this.b;
        yfb yfbVar = (yfb) obj;
        switch (b) {
            case 0:
                tsaVar.getClass();
                wy9Var = new wy9(tsaVar, yfbVar, (byte) 29);
                break;
            default:
                int[] iArr = tsa.y2;
                wy9Var = new wy9(tsaVar, yfbVar, (byte) 29);
                break;
        }
        bm.g3(wy9Var, 100L);
    }
}
