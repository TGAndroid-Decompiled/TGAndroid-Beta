package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d8a implements Runnable {
    public final byte a;
    public final eaa b;
    public final TLRPC.Message c;
    public final boolean d;

    public d8a(eaa eaaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.c0(message.id);
                eaaVar.h0(message.id, z);
                return;
            case 1:
                eaaVar.c0(message.id);
                eaaVar.h0(message.id, z);
                return;
            default:
                eaaVar.f0(message, z);
                return;
        }
    }
}
