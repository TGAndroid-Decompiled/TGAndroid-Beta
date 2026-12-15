package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qic implements Runnable {
    public final byte a;
    public final ric b;
    public final TLObject c;
    public final u71 d;
    public final TLRPC.TL_error e;

    public qic(ric ricVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ricVar;
        this.c = tLObject;
        this.d = u71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        u71 u71Var = this.d;
        ric ricVar = this.b;
        switch (b) {
            case 0:
                sic sicVar = ricVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    sicVar.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                sicVar.getClass();
                return;
            case 1:
                sic sicVar2 = ricVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    ij7.s1(sicVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(sicVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                return;
            default:
                sic sicVar3 = ricVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    sicVar3.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                sicVar3.getClass();
                return;
        }
    }

    public qic(ric ricVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ricVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
