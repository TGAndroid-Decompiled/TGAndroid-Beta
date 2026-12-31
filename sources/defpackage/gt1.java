package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class gt1 extends ei8 {
    public final z77 a;
    public final ds6 b;
    public final ht1 c;

    public gt1(ht1 ht1Var, z77 z77Var, ds6 ds6Var) {
        this.c = ht1Var;
        this.a = z77Var;
        this.b = ds6Var;
    }

    @Override
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        nt1 nt1Var = this.c.a;
        z77 z77Var = this.a;
        z77Var.q = true;
        ds6 ds6Var = this.b;
        if (ds6Var.h == null && !ds6Var.b) {
            ?? tLMethod = new TLMethod();
            x4c x4cVar = new x4c((byte) 0);
            tLMethod.id = x4cVar;
            TLRPC.Photo photo = z77Var.k.action.photo;
            x4cVar.id = photo.id;
            x4cVar.access_hash = photo.access_hash;
            x4cVar.file_reference = photo.file_reference;
            nt1Var.U.getConnectionsManager().sendRequest(tLMethod, new ym(this, z77Var, (byte) 17));
            return;
        }
        wu1 wu1Var = nt1Var.U;
        ft1 ft1Var = new ft1(z77Var, (byte) 0);
        fo5 parentLayout = wu1Var.getParentLayout();
        int currentAccount = wu1Var.getCurrentAccount();
        hr5 hr5Var = new hr5(0, true, true);
        hr5Var.a = wu1Var;
        hr5Var.s(ds6Var);
        hr5Var.b = new po(currentAccount, ft1Var, parentLayout, hr5Var);
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.pb.M(this.a, fileLocation, i, z, false);
    }
}
