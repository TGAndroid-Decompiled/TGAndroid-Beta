package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ica implements Runnable {
    public final byte a;
    public final vea b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public ica(vea veaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = veaVar;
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
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.getMessagesController().Z3(updates, false);
                ul.e3(new wca(veaVar, message, z, (byte) 1));
                return;
            default:
                veaVar.getMessagesController().Z3(updates, false);
                ul.e3(new wca(veaVar, message, z, (byte) 0));
                return;
        }
    }
}
