package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qx6 implements RequestDelegate {
    public final byte a;
    public final sy6 b;
    public final byte c;

    public qx6(sy6 sy6Var, int i, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList<TLRPC.Document> arrayList = null;
        switch (this.a) {
            case 0:
                sy6 sy6Var = this.b;
                Long[] lArr = sy6Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b = this.c;
                lArr[b] = valueOf;
                if (tLObject instanceof l3d) {
                    sy6Var.L0[b] = false;
                    return;
                } else if (tLObject instanceof k3d) {
                    k3d k3dVar = (k3d) tLObject;
                    sy6Var.H0[b] = k3dVar.hash;
                    sy6Var.I0[b] = k3dVar.statuses;
                    sy6Var.getMessagesStorage().a.b(new kg4(sy6Var, b, k3dVar, (byte) 7));
                    nm.h3(new fy6(sy6Var, (byte) 2));
                    return;
                } else {
                    return;
                }
            case 1:
                if (tLObject instanceof mdd) {
                    arrayList = ((mdd) tLObject).gifs;
                }
                this.b.B1(this.c, arrayList, true, 0, true);
                return;
            default:
                byte b2 = this.c;
                if (b2 != 3 && b2 != 7) {
                    if (b2 == 2) {
                        if (tLObject instanceof vbd) {
                            arrayList = ((vbd) tLObject).stickers;
                        }
                    } else if (tLObject instanceof fdd) {
                        arrayList = ((fdd) tLObject).stickers;
                    }
                } else if (tLObject instanceof eed) {
                    arrayList = ((eed) tLObject).stickers;
                }
                this.b.B1(b2, arrayList, false, 0, true);
                return;
        }
    }
}
