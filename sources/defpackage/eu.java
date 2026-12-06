package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class eu implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final ut7 d;

    public eu(qh7 qh7Var, long j, int i) {
        this.d = qh7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                ul.e3(new nc7((o) ut7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                qh7 qh7Var = (qh7) ut7Var;
                HashMap hashMap = qh7Var.m5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public eu(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
