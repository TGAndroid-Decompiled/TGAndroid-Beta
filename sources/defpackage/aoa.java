package defpackage;

import org.telegram.tgnet.TLRPC;
public final class aoa implements Runnable {
    public final byte a;
    public final wpa b;
    public final TLRPC.Message c;
    public final boolean d;

    public aoa(wpa wpaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.c0(message.id);
                wpaVar.h0(message.id, z);
                return;
            case 1:
                wpaVar.c0(message.id);
                wpaVar.h0(message.id, z);
                return;
            default:
                wpaVar.f0(message, z);
                return;
        }
    }
}
