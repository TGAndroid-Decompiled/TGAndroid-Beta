package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oaa implements Runnable {
    public final byte a;
    public final oca b;
    public final TLRPC.Message c;
    public final boolean d;

    public oaa(oca ocaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.c0(message.id);
                ocaVar.h0(message.id, z);
                return;
            case 1:
                ocaVar.c0(message.id);
                ocaVar.h0(message.id, z);
                return;
            default:
                ocaVar.f0(message, z);
                return;
        }
    }
}
