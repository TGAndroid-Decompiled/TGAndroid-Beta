package defpackage;

import org.telegram.tgnet.TLRPC;
public final class aaa implements Runnable {
    public final byte a;
    public final oca b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public aaa(oca ocaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ocaVar;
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
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.getMessagesController().Y3(updates, false);
                gl.d3(new oaa(ocaVar, message, z, (byte) 1));
                return;
            default:
                ocaVar.getMessagesController().Y3(updates, false);
                gl.d3(new oaa(ocaVar, message, z, (byte) 0));
                return;
        }
    }
}
