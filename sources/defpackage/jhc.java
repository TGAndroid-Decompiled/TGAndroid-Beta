package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jhc implements Runnable {
    public final byte a;
    public final khc b;
    public final TLObject c;
    public final r71 d;
    public final TLRPC.TL_error e;

    public jhc(khc khcVar, TLObject tLObject, r71 r71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = khcVar;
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
        khc khcVar = this.b;
        switch (b) {
            case 0:
                lhc lhcVar = khcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    lhcVar.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                lhcVar.getClass();
                return;
            case 1:
                lhc lhcVar2 = khcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    xi7.s1(lhcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(lhcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                return;
            default:
                lhc lhcVar3 = khcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    lhcVar3.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                lhcVar3.getClass();
                return;
        }
    }

    public jhc(khc khcVar, r71 r71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = khcVar;
        this.d = r71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
