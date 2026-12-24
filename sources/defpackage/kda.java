package defpackage;
public final class kda implements Runnable {
    public final byte a;
    public final pda b;

    public kda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                pdaVar.Z0(true);
                return;
            case 1:
                pdaVar.e1(true, false);
                return;
            case 2:
                pdaVar.U0();
                return;
            case 3:
                pdaVar.e1(true, false);
                return;
            case 4:
                pdaVar.e1(true, false);
                return;
            case 5:
                pdaVar.e1(true, false);
                return;
            case 6:
                pdaVar.V1.clear();
                pdaVar.W1.clear();
                pdaVar.dismiss();
                return;
            default:
                pdaVar.dismiss();
                return;
        }
    }
}
