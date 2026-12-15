package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class ku implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final qv7 d;

    public ku(oj7 oj7Var, long j, int i) {
        this.d = oj7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new je7((o) qv7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                oj7 oj7Var = (oj7) qv7Var;
                HashMap hashMap = oj7Var.m5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public ku(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
