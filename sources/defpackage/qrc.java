package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qrc implements Runnable {
    public final byte a;
    public final rrc b;
    public final TLObject c;
    public final l81 d;
    public final TLRPC.TL_error e;

    public qrc(rrc rrcVar, TLObject tLObject, l81 l81Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = rrcVar;
        this.c = tLObject;
        this.d = l81Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        l81 l81Var = this.d;
        rrc rrcVar = this.b;
        switch (b) {
            case 0:
                src srcVar = rrcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    srcVar.getClass();
                    z = false;
                }
                l81Var.a(Boolean.valueOf(z));
                srcVar.getClass();
                return;
            case 1:
                src srcVar2 = rrcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    ep7.s1(srcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                y51.a(srcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                l81Var.a(Boolean.valueOf(z));
                return;
            default:
                src srcVar3 = rrcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    srcVar3.getClass();
                    z = false;
                }
                l81Var.a(Boolean.valueOf(z));
                srcVar3.getClass();
                return;
        }
    }

    public qrc(rrc rrcVar, l81 l81Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = rrcVar;
        this.d = l81Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
