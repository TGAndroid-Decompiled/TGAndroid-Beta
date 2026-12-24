package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class ku implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final tw7 d;

    public ku(pk7 pk7Var, long j, int i) {
        this.d = pk7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                bm.g3(new kf7((o) tw7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                pk7 pk7Var = (pk7) tw7Var;
                HashMap hashMap = pk7Var.m5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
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
