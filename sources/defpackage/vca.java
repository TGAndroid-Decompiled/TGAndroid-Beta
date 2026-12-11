package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vca implements Runnable {
    public final byte a;
    public final ifa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public vca(ifa ifaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.getMessagesController().Z3(updates, false);
                am.f3(new jda(ifaVar, message, z, (byte) 1));
                return;
            default:
                ifaVar.getMessagesController().Z3(updates, false);
                am.f3(new jda(ifaVar, message, z, (byte) 0));
                return;
        }
    }
}
