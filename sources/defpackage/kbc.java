package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kbc implements Runnable {
    public final byte a;
    public final lbc b;
    public final TLObject c;
    public final j61 d;
    public final TLRPC.TL_error e;

    public kbc(lbc lbcVar, TLObject tLObject, j61 j61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = lbcVar;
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
        lbc lbcVar = this.b;
        switch (b) {
            case 0:
                mbc mbcVar = lbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    mbcVar.getClass();
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                mbcVar.getClass();
                return;
            case 1:
                mbc mbcVar2 = lbcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    ce7.s1(mbcVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                z31.a(mbcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                return;
            default:
                mbc mbcVar3 = lbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    mbcVar3.getClass();
                    z = false;
                }
                j61Var.a(Boolean.valueOf(z));
                mbcVar3.getClass();
                return;
        }
    }

    public kbc(lbc lbcVar, j61 j61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lbcVar;
        this.d = j61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
