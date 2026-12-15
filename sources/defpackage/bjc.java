package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bjc implements Runnable {
    public final byte a;
    public final cjc b;
    public final TLObject c;
    public final u71 d;
    public final TLRPC.TL_error e;

    public bjc(cjc cjcVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = cjcVar;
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
        cjc cjcVar = this.b;
        switch (b) {
            case 0:
                djc djcVar = cjcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    djcVar.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                djcVar.getClass();
                return;
            case 1:
                djc djcVar2 = cjcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    oj7.s1(djcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(djcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                return;
            default:
                djc djcVar3 = cjcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    djcVar3.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                djcVar3.getClass();
                return;
        }
    }

    public bjc(cjc cjcVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = cjcVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
