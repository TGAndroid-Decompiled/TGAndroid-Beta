package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k8a implements Runnable {
    public final byte a;
    public final jaa b;
    public final TLRPC.Message c;
    public final boolean d;

    public k8a(jaa jaaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.c0(message.id);
                jaaVar.h0(message.id, z);
                return;
            case 1:
                jaaVar.c0(message.id);
                jaaVar.h0(message.id, z);
                return;
            default:
                jaaVar.f0(message, z);
                return;
        }
    }
}
