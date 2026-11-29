package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class mu implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final kp7 d;

    public mu(ye7 ye7Var, long j, int i) {
        this.d = ye7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                hm.c3(new u97((o) kp7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                ye7 ye7Var = (ye7) kp7Var;
                HashMap hashMap = ye7Var.j5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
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
