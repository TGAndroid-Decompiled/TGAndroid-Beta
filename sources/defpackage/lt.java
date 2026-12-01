package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class lt implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final gr7 d;

    public lt(fg7 fg7Var, long j, int i) {
        this.d = fg7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gr7 gr7Var = this.d;
        switch (b) {
            case 0:
                gl.d3(new bb7((o) gr7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                fg7 fg7Var = (fg7) gr7Var;
                HashMap hashMap = fg7Var.i5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public lt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
