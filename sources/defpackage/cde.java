package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cde implements Runnable {
    public final byte a;
    public final dde b;
    public final TLObject c;
    public final f91 d;
    public final TLRPC.TL_error e;

    public cde(dde ddeVar, TLObject tLObject, f91 f91Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ddeVar;
        this.c = tLObject;
        this.d = f91Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        f91 f91Var = this.d;
        dde ddeVar = this.b;
        switch (b) {
            case 0:
                ede edeVar = ddeVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    edeVar.getClass();
                    z = false;
                }
                f91Var.a(Boolean.valueOf(z));
                edeVar.getClass();
                return;
            case 1:
                ede edeVar2 = ddeVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    kq7.w1(edeVar2.a).f4((TLRPC.Updates) tLObject, false);
                }
                s61.a(edeVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                f91Var.a(Boolean.valueOf(z));
                return;
            default:
                ede edeVar3 = ddeVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    edeVar3.getClass();
                    z = false;
                }
                f91Var.a(Boolean.valueOf(z));
                edeVar3.getClass();
                return;
        }
    }

    public cde(dde ddeVar, f91 f91Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ddeVar;
        this.d = f91Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
