package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pqa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final z77 d;
    public final hc2 e;
    public final dpd f;

    public pqa(TLRPC.Document document, int i, z77 z77Var, hc2 hc2Var, dpd dpdVar, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = z77Var;
        this.e = hc2Var;
        this.f = dpdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dpd dpdVar = this.f;
        hc2 hc2Var = this.e;
        z77 z77Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ls3.q(i).a(le4.t(null, document), z77Var, hc2Var);
                le4.I(i).a0(document, dpdVar, 1, 1);
                return;
            default:
                ls3.q(i).a(le4.t(null, document), z77Var, hc2Var);
                le4.I(i).a0(document, dpdVar, 1, 1);
                return;
        }
    }
}
