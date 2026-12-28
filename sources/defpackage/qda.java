package defpackage;
public final class qda implements Runnable {
    public final byte a;
    public final vfa b;
    public final ezc c;

    public qda(vfa vfaVar, ezc ezcVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = ezcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ezc ezcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().f4(ezcVar, false);
                return;
            default:
                vfaVar.getMessagesController().f4(ezcVar, false);
                return;
        }
    }
}
