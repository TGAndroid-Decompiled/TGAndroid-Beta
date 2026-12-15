package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qf4 implements Runnable {
    public final byte a;
    public final wf4 b;
    public final TLRPC.Document c;
    public final boolean d;

    public qf4(wf4 wf4Var, TLRPC.Document document, boolean z, byte b) {
        this.a = b;
        this.b = wf4Var;
        this.c = document;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Document document = this.c;
        wf4 wf4Var = this.b;
        switch (b) {
            case 0:
                wf4Var.f0(document, z);
                return;
            default:
                wf4Var.c0(document, z);
                return;
        }
    }
}
