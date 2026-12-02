package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tec implements Runnable {
    public final byte a;
    public final uec b;
    public final TLObject c;
    public final g71 d;
    public final TLRPC.TL_error e;

    public tec(uec uecVar, TLObject tLObject, g71 g71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = uecVar;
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
        uec uecVar = this.b;
        switch (b) {
            case 0:
                vec vecVar = uecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vecVar.getClass();
                    z = false;
                }
                g71Var.a(Boolean.valueOf(z));
                vecVar.getClass();
                return;
            case 1:
                vec vecVar2 = uecVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    zg7.s1(vecVar2.a).X3((TLRPC.Updates) tLObject, false);
                }
                w41.a(vecVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                g71Var.a(Boolean.valueOf(z));
                return;
            default:
                vec vecVar3 = uecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vecVar3.getClass();
                    z = false;
                }
                g71Var.a(Boolean.valueOf(z));
                vecVar3.getClass();
                return;
        }
    }

    public tec(uec uecVar, g71 g71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uecVar;
        this.d = g71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
