package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class eu1 extends zm8 {
    public final dc7 a;
    public final bw6 b;
    public final fu1 c;

    public eu1(fu1 fu1Var, dc7 dc7Var, bw6 bw6Var) {
        this.c = fu1Var;
        this.a = dc7Var;
        this.b = bw6Var;
    }

    @Override
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        lu1 lu1Var = this.c.a;
        dc7 dc7Var = this.a;
        dc7Var.q = true;
        bw6 bw6Var = this.b;
        if (bw6Var.h == null && !bw6Var.b) {
            ?? tLMethod = new TLMethod();
            w8c w8cVar = new w8c((byte) 0);
            tLMethod.id = w8cVar;
            TLRPC.Photo photo = dc7Var.k.action.photo;
            w8cVar.id = photo.id;
            w8cVar.access_hash = photo.access_hash;
            w8cVar.file_reference = photo.file_reference;
            lu1Var.U.getConnectionsManager().sendRequest(tLMethod, new wm(this, dc7Var, (byte) 17));
            return;
        }
        yv1 yv1Var = lu1Var.U;
        du1 du1Var = new du1(dc7Var, (byte) 0);
        lr5 parentLayout = yv1Var.getParentLayout();
        int currentAccount = yv1Var.getCurrentAccount();
        qu5 qu5Var = new qu5(0, true, true);
        qu5Var.a = yv1Var;
        qu5Var.s(bw6Var);
        qu5Var.b = new no(currentAccount, du1Var, parentLayout, qu5Var);
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.pb.M(this.a, fileLocation, i, z, false);
    }
}
