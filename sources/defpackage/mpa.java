package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mpa implements Runnable {
    public final byte a;
    public final eqa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public mpa(eqa eqaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = eqaVar;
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
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().d4(updates, false);
                cn.g3(new ioa(eqaVar, message, z, (byte) 1));
                return;
            default:
                eqaVar.getMessagesController().d4(updates, false);
                cn.g3(new ioa(eqaVar, message, z, (byte) 0));
                return;
        }
    }
}
