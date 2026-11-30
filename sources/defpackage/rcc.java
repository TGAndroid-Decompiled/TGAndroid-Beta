package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rcc implements Runnable {
    public final byte a;
    public final scc b;
    public final TLObject c;
    public final j61 d;
    public final TLRPC.TL_error e;

    public rcc(scc sccVar, TLObject tLObject, j61 j61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = sccVar;
        this.c = tLObject;
        this.d = j61Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        j61 j61Var = this.d;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                tcc tccVar = sccVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    tccVar.getClass();
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                tccVar.getClass();
                return;
            case 1:
                tcc tccVar2 = sccVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    ef7.s1(tccVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                z31.a(tccVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                return;
            default:
                tcc tccVar3 = sccVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    tccVar3.getClass();
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                tccVar3.getClass();
                return;
        }
    }

    public rcc(scc sccVar, j61 j61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = sccVar;
        this.d = j61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
