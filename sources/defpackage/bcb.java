package defpackage;
public final class bcb implements Runnable {
    public final byte a;
    public final ccb b;

    public bcb(ccb ccbVar, byte b) {
        this.a = b;
        this.b = ccbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ccb ccbVar = this.b;
        switch (b) {
            case 0:
                dcb dcbVar = ccbVar.v;
                dcbVar.s = 0;
                dcbVar.requestLayout();
                ecb ecbVar = dcbVar.L;
                ecbVar.L(ecbVar.getWidth(), ecbVar.getHeight());
                ecbVar.requestLayout();
                return;
            case 1:
                dcb dcbVar2 = ccbVar.v;
                dcbVar2.s = 0;
                dcbVar2.requestLayout();
                ecb ecbVar2 = dcbVar2.L;
                ecbVar2.L(ecbVar2.getWidth(), ecbVar2.getHeight());
                ecbVar2.requestLayout();
                return;
            case 2:
                ccbVar.v.post(new bcb(ccbVar, (byte) 3));
                return;
            default:
                ccbVar.v.y = true;
                return;
        }
    }
}
