package defpackage;

import org.telegram.tgnet.TLRPC;
public final class caa implements Runnable {
    public final byte a;
    public final kca b;
    public final TLRPC.Updates c;

    public caa(kca kcaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = kcaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        kca kcaVar = this.b;
        switch (b) {
            case 0:
                kcaVar.getMessagesController().Y3(updates, false);
                return;
            default:
                kcaVar.getMessagesController().Y3(updates, false);
                return;
        }
    }
}
