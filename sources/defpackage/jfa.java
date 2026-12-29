package defpackage;
public final class jfa implements Runnable {
    public final byte a;
    public final oha b;
    public final y1d c;

    public jfa(oha ohaVar, y1d y1dVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = y1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y1d y1dVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().d4(y1dVar, false);
                return;
            default:
                ohaVar.getMessagesController().d4(y1dVar, false);
                return;
        }
    }
}
