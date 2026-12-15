package defpackage;
public final class feb implements Runnable {
    public final byte a;
    public final seb b;

    public feb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.j1.f();
                return;
            case 1:
                sebVar.j1.f();
                return;
            case 2:
                sebVar.dismiss();
                sy6.d0(sebVar.a).i2(sebVar.getContext(), sebVar.I1, 1, sebVar.B1, false, false);
                return;
            case 3:
                oj7.s1(sebVar.a).I3("stickers", sebVar.B1, 1, null);
                return;
            default:
                sebVar.dismiss();
                sy6.d0(sebVar.a).i2(sebVar.getContext(), sebVar.I1, 1, sebVar.B1, false, false);
                return;
        }
    }
}
