package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sga implements Runnable {
    public final byte a;
    public final pia b;
    public final TLRPC.Message c;
    public final boolean d;

    public sga(pia piaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.c0(message.id);
                piaVar.h0(message.id, z);
                return;
            case 1:
                piaVar.c0(message.id);
                piaVar.h0(message.id, z);
                return;
            default:
                piaVar.f0(message, z);
                return;
        }
    }
}
