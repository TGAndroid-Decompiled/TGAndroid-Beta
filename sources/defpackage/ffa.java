package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ffa implements Runnable {
    public final byte a;
    public final vfa b;
    public final ezc c;
    public final TLRPC.Message d;
    public final boolean e;

    public ffa(vfa vfaVar, ezc ezcVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = ezcVar;
        this.d = message;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        ezc ezcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().f4(ezcVar, false);
                nm.h3(new zda(vfaVar, message, z, (byte) 0));
                return;
            default:
                vfaVar.getMessagesController().f4(ezcVar, false);
                nm.h3(new zda(vfaVar, message, z, (byte) 1));
                return;
        }
    }
}
