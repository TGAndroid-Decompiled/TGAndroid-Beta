package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class mv implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final f38 d;

    public mv(pq7 pq7Var, long j, int i) {
        this.d = pq7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new ll7((o) f38Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                pq7 pq7Var = (pq7) f38Var;
                HashMap hashMap = pq7Var.q5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public mv(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
