package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class mv implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final r28 d;

    public mv(cq7 cq7Var, long j, int i) {
        this.d = cq7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new vk7((o) r28Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                cq7 cq7Var = (cq7) r28Var;
                HashMap hashMap = cq7Var.q5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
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
