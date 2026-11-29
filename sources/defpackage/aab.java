package defpackage;
public final class aab implements Runnable {
    public final byte a;
    public final cab b;

    public aab(cab cabVar, byte b) {
        this.a = b;
        this.b = cabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cab cabVar = this.b;
        switch (b) {
            case 0:
                dab dabVar = cabVar.v;
                dabVar.s = 0;
                dabVar.requestLayout();
                eab eabVar = dabVar.L;
                eabVar.L(eabVar.getWidth(), eabVar.getHeight());
                eabVar.requestLayout();
                return;
            case 1:
                dab dabVar2 = cabVar.v;
                dabVar2.s = 0;
                dabVar2.requestLayout();
                eab eabVar2 = dabVar2.L;
                eabVar2.L(eabVar2.getWidth(), eabVar2.getHeight());
                eabVar2.requestLayout();
                return;
            case 2:
                cabVar.v.post(new aab(cabVar, (byte) 3));
                return;
            default:
                cabVar.v.y = true;
                return;
        }
    }
}
