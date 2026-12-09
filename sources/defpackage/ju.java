package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class ju implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final zu7 d;

    public ju(xi7 xi7Var, long j, int i) {
        this.d = xi7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new sd7((o) zu7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                xi7 xi7Var = (xi7) zu7Var;
                HashMap hashMap = xi7Var.m5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public ju(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
