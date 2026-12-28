package defpackage;
public final class oda implements Runnable {
    public final byte a;
    public final vfa b;
    public final dwc c;

    public oda(vfa vfaVar, dwc dwcVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = dwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dwc dwcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().c4(dwcVar.pts, dwcVar.pts_count, dwcVar.message.peer_id.channel_id);
                return;
            default:
                vfaVar.getMessagesController().c4(dwcVar.pts, dwcVar.pts_count, dwcVar.message.peer_id.channel_id);
                return;
        }
    }
}
