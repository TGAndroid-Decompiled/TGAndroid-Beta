package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class bh6 implements RequestDelegate {
    public final byte a;
    public final ih6 b;

    public bh6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                if (jxbVar == null) {
                    ih6Var.getMessagesController().d4((g8d) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (jxbVar == null) {
                    ih6Var.getMessagesController().d4((g8d) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof xkd) {
                    xkd xkdVar = (xkd) tLObject;
                    ih6Var.getMessagesController().b4(xkdVar.pts, -1, xkdVar.pts_count);
                    return;
                }
                ih6Var.getClass();
                return;
        }
    }
}
