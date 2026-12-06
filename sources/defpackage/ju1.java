package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ju1 extends qj8 {
    public final k97 a;
    public final ct6 b;
    public final ku1 c;

    public ju1(ku1 ku1Var, k97 k97Var, ct6 ct6Var) {
        this.c = ku1Var;
        this.a = k97Var;
        this.b = ct6Var;
    }

    @Override
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        pu1 pu1Var = this.c.a;
        k97 k97Var = this.a;
        k97Var.q = true;
        ct6 ct6Var = this.b;
        if (ct6Var.h == null && !ct6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = k97Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            pu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new dm(this, k97Var, (byte) 17));
            return;
        }
        gw1 gw1Var = pu1Var.R;
        iu1 iu1Var = new iu1(k97Var, (byte) 0);
        fp5 parentLayout = gw1Var.getParentLayout();
        int currentAccount = gw1Var.getCurrentAccount();
        is5 is5Var = new is5(0, true, true);
        is5Var.a = gw1Var;
        is5Var.s(ct6Var);
        is5Var.b = new sn(currentAccount, iu1Var, parentLayout, is5Var);
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}
