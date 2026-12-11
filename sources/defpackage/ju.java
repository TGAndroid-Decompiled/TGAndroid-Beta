package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class ju implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final nu7 d;

    public ju(li7 li7Var, long j, int i) {
        this.d = li7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                am.f3(new gd7((o) nu7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                li7 li7Var = (li7) nu7Var;
                HashMap hashMap = li7Var.m5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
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
