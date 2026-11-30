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
    public final ap7 d;

    public mt(ce7 ce7Var, long j, int i) {
        this.d = ce7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new y87((o) ap7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                ce7 ce7Var = (ce7) ap7Var;
                HashMap hashMap = ce7Var.i5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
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
