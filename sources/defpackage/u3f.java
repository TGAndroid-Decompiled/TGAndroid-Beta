package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u3f implements Runnable {
    public final byte a;
    public final v3f b;
    public final TLObject c;
    public final a81 d;
    public final TLRPC.TL_error e;

    public u3f(v3f v3fVar, TLObject tLObject, a81 a81Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = v3fVar;
        this.c = tLObject;
        this.d = a81Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hqb hqbVar = hqb.boolTrue;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        a81 a81Var = this.d;
        v3f v3fVar = this.b;
        switch (b) {
            case 0:
                w3f w3fVar = v3fVar.i;
                if (!emb.d(hqbVar, tLObject) || tL_error != null) {
                    w3fVar.getClass();
                    z = false;
                }
                a81Var.a(Boolean.valueOf(z));
                w3fVar.getClass();
                return;
            case 1:
                w3f w3fVar2 = v3fVar.i;
                boolean z2 = tLObject instanceof ezc;
                if (z2) {
                    gj7.w1(w3fVar2.a).f4((ezc) tLObject, false);
                }
                p51.a(w3fVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                a81Var.a(Boolean.valueOf(z));
                return;
            default:
                w3f w3fVar3 = v3fVar.i;
                if (!emb.d(hqbVar, tLObject) || tL_error != null) {
                    w3fVar3.getClass();
                    z = false;
                }
                a81Var.a(Boolean.valueOf(z));
                w3fVar3.getClass();
                return;
        }
    }

    public u3f(v3f v3fVar, a81 a81Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = v3fVar;
        this.d = a81Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
