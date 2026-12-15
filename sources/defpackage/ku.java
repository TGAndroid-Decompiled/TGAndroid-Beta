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
    public final ov7 d;

    public ku(mj7 mj7Var, long j, int i) {
        this.d = mj7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new he7((o) ov7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                mj7 mj7Var = (mj7) ov7Var;
                HashMap hashMap = mj7Var.m5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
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
