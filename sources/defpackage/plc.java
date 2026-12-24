package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class plc implements Runnable {
    public final byte a;
    public final qlc b;
    public final TLObject c;
    public final r71 d;
    public final TLRPC.TL_error e;

    public plc(qlc qlcVar, TLObject tLObject, r71 r71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = qlcVar;
        this.c = tLObject;
        this.d = r71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        r71 r71Var = this.d;
        qlc qlcVar = this.b;
        switch (b) {
            case 0:
                rlc rlcVar = qlcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rlcVar.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                rlcVar.getClass();
                return;
            case 1:
                rlc rlcVar2 = qlcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    pk7.u1(rlcVar2.a).b4((TLRPC.Updates) tLObject, false);
                }
                e51.a(rlcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                return;
            default:
                rlc rlcVar3 = qlcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rlcVar3.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                rlcVar3.getClass();
                return;
        }
    }

    public plc(qlc qlcVar, r71 r71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qlcVar;
        this.d = r71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
