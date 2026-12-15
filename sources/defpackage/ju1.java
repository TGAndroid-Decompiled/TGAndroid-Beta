package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ju1 extends ol8 {
    public final xa7 a;
    public final qu6 b;
    public final ku1 c;

    public ju1(ku1 ku1Var, xa7 xa7Var, qu6 qu6Var) {
        this.c = ku1Var;
        this.a = xa7Var;
        this.b = qu6Var;
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        pu1 pu1Var = this.c.a;
        xa7 xa7Var = this.a;
        xa7Var.q = true;
        qu6 qu6Var = this.b;
        if (qu6Var.h == null && !qu6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = xa7Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            pu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new km(this, xa7Var, (byte) 17));
            return;
        }
        gw1 gw1Var = pu1Var.R;
        iu1 iu1Var = new iu1(xa7Var, (byte) 0);
        dr5 parentLayout = gw1Var.getParentLayout();
        int currentAccount = gw1Var.getCurrentAccount();
        gu5 gu5Var = new gu5(0, true, true);
        gu5Var.a = gw1Var;
        gu5Var.s(qu6Var);
        gu5Var.b = new ao(currentAccount, iu1Var, parentLayout, gu5Var);
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.ib.M(this.a, fileLocation, i, z, false);
    }
}
