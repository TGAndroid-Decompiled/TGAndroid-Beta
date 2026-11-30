package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class mt implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final hq7 d;

    public mt(ef7 ef7Var, long j, int i) {
        this.d = ef7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                hl.d3(new aa7((o) hq7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                ef7 ef7Var = (ef7) hq7Var;
                HashMap hashMap = ef7Var.i5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public mt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
