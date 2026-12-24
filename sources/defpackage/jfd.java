package defpackage;
public final class jfd implements mz3 {
    public final byte a;
    public final ofd b;

    public jfd(ofd ofdVar, byte b) {
        this.a = b;
        this.b = ofdVar;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        ofd ofdVar = this.b;
        switch (b) {
            case 0:
                ofdVar.c.setScaleX(f);
                ofdVar.c.setScaleY(f);
                return;
            default:
                ofdVar.T = f2;
                return;
        }
    }
}
