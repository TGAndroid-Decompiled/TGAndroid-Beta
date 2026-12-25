package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class psc implements Runnable {
    public final byte a;
    public final qsc b;
    public final TLObject c;
    public final j91 d;
    public final TLRPC.TL_error e;

    public psc(qsc qscVar, TLObject tLObject, j91 j91Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = qscVar;
        this.c = tLObject;
        this.d = j91Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        j91 j91Var = this.d;
        qsc qscVar = this.b;
        switch (b) {
            case 0:
                rsc rscVar = qscVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rscVar.getClass();
                    z = false;
                }
                j91Var.a(Boolean.valueOf(z));
                rscVar.getClass();
                return;
            case 1:
                rsc rscVar2 = qscVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    cq7.w1(rscVar2.a).e4((TLRPC.Updates) tLObject, false);
                }
                w61.a(rscVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                j91Var.a(Boolean.valueOf(z));
                return;
            default:
                rsc rscVar3 = qscVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rscVar3.getClass();
                    z = false;
                }
                j91Var.a(Boolean.valueOf(z));
                rscVar3.getClass();
                return;
        }
    }

    public psc(qsc qscVar, j91 j91Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qscVar;
        this.d = j91Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
