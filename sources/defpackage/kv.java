package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class kv implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final a38 d;

    public kv(kq7 kq7Var, long j, int i) {
        this.d = kq7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a38 a38Var = this.d;
        switch (b) {
            case 0:
                an.h3(new zk7((o) a38Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                kq7 kq7Var = (kq7) a38Var;
                HashMap hashMap = kq7Var.q5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public kv(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
