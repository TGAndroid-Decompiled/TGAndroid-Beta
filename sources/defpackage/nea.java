package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nea implements Runnable {
    public final byte a;
    public final nga b;
    public final TLRPC.Message c;
    public final boolean d;

    public nea(nga ngaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.c0(message.id);
                ngaVar.h0(message.id, z);
                return;
            case 1:
                ngaVar.c0(message.id);
                ngaVar.h0(message.id, z);
                return;
            default:
                ngaVar.f0(message, z);
                return;
        }
    }
}
