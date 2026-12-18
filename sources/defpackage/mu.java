package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class mu implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final r18 d;

    public mu(ep7 ep7Var, long j, int i) {
        this.d = ep7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                cm.f3(new zj7((o) r18Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                ep7 ep7Var = (ep7) r18Var;
                HashMap hashMap = ep7Var.p5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public mu(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
