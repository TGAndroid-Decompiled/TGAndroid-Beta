package defpackage;
public final class nda implements Runnable {
    public final byte a;
    public final vfa b;
    public final gwc c;

    public nda(vfa vfaVar, gwc gwcVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = gwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gwc gwcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().d4(gwcVar.pts, -1, gwcVar.pts_count);
                return;
            case 1:
                vfaVar.getMessagesController().d4(gwcVar.pts, -1, gwcVar.pts_count);
                return;
            default:
                vfaVar.getMessagesController().d4(gwcVar.pts, -1, gwcVar.pts_count);
                return;
        }
    }
}
