package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class igc implements Runnable {
    public final byte a;
    public final jgc b;
    public final TLObject c;
    public final h71 d;
    public final TLRPC.TL_error e;

    public igc(jgc jgcVar, TLObject tLObject, h71 h71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = jgcVar;
        this.c = tLObject;
        this.d = h71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        h71 h71Var = this.d;
        jgc jgcVar = this.b;
        switch (b) {
            case 0:
                kgc kgcVar = jgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    kgcVar.getClass();
                    z = false;
                }
                h71Var.a(Boolean.valueOf(z));
                kgcVar.getClass();
                return;
            case 1:
                kgc kgcVar2 = jgcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    kh7.s1(kgcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                x41.a(kgcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                h71Var.a(Boolean.valueOf(z));
                return;
            default:
                kgc kgcVar3 = jgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    kgcVar3.getClass();
                    z = false;
                }
                h71Var.a(Boolean.valueOf(z));
                kgcVar3.getClass();
                return;
        }
    }

    public igc(jgc jgcVar, h71 h71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = jgcVar;
        this.d = h71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
