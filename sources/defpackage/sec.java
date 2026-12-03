package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sec implements Runnable {
    public final byte a;
    public final tec b;
    public final TLObject c;
    public final g71 d;
    public final TLRPC.TL_error e;

    public sec(tec tecVar, TLObject tLObject, g71 g71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = tecVar;
        this.c = tLObject;
        this.d = g71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        g71 g71Var = this.d;
        tec tecVar = this.b;
        switch (b) {
            case 0:
                uec uecVar = tecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    uecVar.getClass();
                    z = false;
                }
                g71Var.a(Boolean.valueOf(z));
                uecVar.getClass();
                return;
            case 1:
                uec uecVar2 = tecVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    yg7.s1(uecVar2.a).X3((TLRPC.Updates) tLObject, false);
                }
                w41.a(uecVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                g71Var.a(Boolean.valueOf(z));
                return;
            default:
                uec uecVar3 = tecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    uecVar3.getClass();
                    z = false;
                }
                g71Var.a(Boolean.valueOf(z));
                uecVar3.getClass();
                return;
        }
    }

    public sec(tec tecVar, g71 g71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = tecVar;
        this.d = g71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
