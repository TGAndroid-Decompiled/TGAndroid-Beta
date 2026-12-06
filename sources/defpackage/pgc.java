package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pgc implements Runnable {
    public final byte a;
    public final qgc b;
    public final TLObject c;
    public final m71 d;
    public final TLRPC.TL_error e;

    public pgc(qgc qgcVar, TLObject tLObject, m71 m71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = qgcVar;
        this.c = tLObject;
        this.d = m71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        m71 m71Var = this.d;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                rgc rgcVar = qgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rgcVar.getClass();
                    z = false;
                }
                m71Var.a(Boolean.valueOf(z));
                rgcVar.getClass();
                return;
            case 1:
                rgc rgcVar2 = qgcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    qh7.s1(rgcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                c51.a(rgcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                m71Var.a(Boolean.valueOf(z));
                return;
            default:
                rgc rgcVar3 = qgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rgcVar3.getClass();
                    z = false;
                }
                m71Var.a(Boolean.valueOf(z));
                rgcVar3.getClass();
                return;
        }
    }

    public pgc(qgc qgcVar, m71 m71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qgcVar;
        this.d = m71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
