package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vbc implements Runnable {
    public final byte a;
    public final wbc b;
    public final TLObject c;
    public final i71 d;
    public final TLRPC.TL_error e;

    public vbc(wbc wbcVar, TLObject tLObject, i71 i71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = wbcVar;
        this.c = tLObject;
        this.d = i71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        i71 i71Var = this.d;
        wbc wbcVar = this.b;
        switch (b) {
            case 0:
                xbc xbcVar = wbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    xbcVar.getClass();
                    z = false;
                }
                i71Var.a(Boolean.valueOf(z));
                xbcVar.getClass();
                return;
            case 1:
                xbc xbcVar2 = wbcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    ye7.t1(xbcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                y41.a(xbcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                i71Var.a(Boolean.valueOf(z));
                return;
            default:
                xbc xbcVar3 = wbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    xbcVar3.getClass();
                    z = false;
                }
                i71Var.a(Boolean.valueOf(z));
                xbcVar3.getClass();
                return;
        }
    }

    public vbc(wbc wbcVar, i71 i71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wbcVar;
        this.d = i71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
