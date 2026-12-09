package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qda implements Runnable {
    public final byte a;
    public final qfa b;
    public final TLRPC.Message c;
    public final boolean d;

    public qda(qfa qfaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.c0(message.id);
                qfaVar.h0(message.id, z);
                return;
            case 1:
                qfaVar.c0(message.id);
                qfaVar.h0(message.id, z);
                return;
            default:
                qfaVar.f0(message, z);
                return;
        }
    }
}
