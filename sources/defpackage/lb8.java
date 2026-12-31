package defpackage;
public final class lb8 implements Runnable {
    public final byte a;
    public final tcb b;

    public lb8(tcb tcbVar, byte b) {
        this.a = b;
        this.b = tcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tcb tcbVar = this.b;
        switch (b) {
            case 0:
                tcbVar.dismiss();
                return;
            case 1:
                tcbVar.dismiss();
                return;
            default:
                tcbVar.onBackPressed();
                return;
        }
    }
}
