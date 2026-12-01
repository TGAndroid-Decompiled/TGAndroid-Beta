package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tdc implements Runnable {
    public final byte a;
    public final udc b;
    public final TLObject c;
    public final u61 d;
    public final TLRPC.TL_error e;

    public tdc(udc udcVar, TLObject tLObject, u61 u61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = udcVar;
        this.c = tLObject;
        this.d = u61Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        u61 u61Var = this.d;
        udc udcVar = this.b;
        switch (b) {
            case 0:
                vdc vdcVar = udcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vdcVar.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                vdcVar.getClass();
                return;
            case 1:
                vdc vdcVar2 = udcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    fg7.s1(vdcVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                k41.a(vdcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                return;
            default:
                vdc vdcVar3 = udcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vdcVar3.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                vdcVar3.getClass();
                return;
        }
    }

    public tdc(udc udcVar, u61 u61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = udcVar;
        this.d = u61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
