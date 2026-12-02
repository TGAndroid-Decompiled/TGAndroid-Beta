package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eu1 extends bi8 {
    public final t87 a;
    public final ls6 b;
    public final fu1 c;

    public eu1(fu1 fu1Var, t87 t87Var, ls6 ls6Var) {
        this.c = fu1Var;
        this.a = t87Var;
        this.b = ls6Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        ku1 ku1Var = this.c.a;
        t87 t87Var = this.a;
        t87Var.q = true;
        ls6 ls6Var = this.b;
        if (ls6Var.h == null && !ls6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = t87Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            ku1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xl(this, t87Var, (byte) 17));
            return;
        }
        bw1 bw1Var = ku1Var.R;
        du1 du1Var = new du1(t87Var, (byte) 0);
        ro5 parentLayout = bw1Var.getParentLayout();
        int currentAccount = bw1Var.getCurrentAccount();
        tr5 tr5Var = new tr5(0, true, true);
        tr5Var.a = bw1Var;
        tr5Var.s(ls6Var);
        tr5Var.b = new mn(currentAccount, du1Var, parentLayout, tr5Var);
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}
