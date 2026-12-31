package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cv6 implements RequestDelegate {
    public final byte a;
    public final cw6 b;
    public final byte c;

    public cv6(cw6 cw6Var, int i, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        ArrayList<TLRPC.Document> arrayList = null;
        switch (this.a) {
            case 0:
                cw6 cw6Var = this.b;
                Long[] lArr = cw6Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b = this.c;
                lArr[b] = valueOf;
                if (tLObject instanceof hed) {
                    cw6Var.L0[b] = false;
                    return;
                } else if (tLObject instanceof ged) {
                    ged gedVar = (ged) tLObject;
                    cw6Var.H0[b] = gedVar.hash;
                    cw6Var.I0[b] = gedVar.statuses;
                    cw6Var.getMessagesStorage().a.b(new he4(cw6Var, b, gedVar, (byte) 7));
                    pm.h3(new rv6(cw6Var, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                if (tLObject instanceof pod) {
                    arrayList = ((pod) tLObject).gifs;
                }
                this.b.B1(this.c, arrayList, true, 0, true);
                return;
            default:
                byte b2 = this.c;
                if (b2 != 3 && b2 != 7) {
                    if (b2 == 2) {
                        if (tLObject instanceof wmd) {
                            arrayList = ((wmd) tLObject).stickers;
                        }
                    } else if (tLObject instanceof iod) {
                        arrayList = ((iod) tLObject).stickers;
                    }
                } else if (tLObject instanceof lpd) {
                    arrayList = ((lpd) tLObject).stickers;
                }
                this.b.B1(b2, arrayList, false, 0, true);
                return;
        }
    }
}
