package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ju1 extends sl8 {
    public final bb7 a;
    public final uu6 b;
    public final ku1 c;

    public ju1(ku1 ku1Var, bb7 bb7Var, uu6 uu6Var) {
        this.c = ku1Var;
        this.a = bb7Var;
        this.b = uu6Var;
    }

    @Override
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        pu1 pu1Var = this.c.a;
        bb7 bb7Var = this.a;
        bb7Var.q = true;
        uu6 uu6Var = this.b;
        if (uu6Var.h == null && !uu6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = bb7Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            pu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new km(this, bb7Var, (byte) 17));
            return;
        }
        gw1 gw1Var = pu1Var.R;
        iu1 iu1Var = new iu1(bb7Var, (byte) 0);
        gr5 parentLayout = gw1Var.getParentLayout();
        int currentAccount = gw1Var.getCurrentAccount();
        ju5 ju5Var = new ju5(0, true, true);
        ju5Var.a = gw1Var;
        ju5Var.s(uu6Var);
        ju5Var.b = new ao(currentAccount, iu1Var, parentLayout, ju5Var);
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.ib.M(this.a, fileLocation, i, z, false);
    }
}
