package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rt1 extends kh8 {
    public final a87 a;
    public final sr6 b;
    public final st1 c;

    public rt1(st1 st1Var, a87 a87Var, sr6 sr6Var) {
        this.c = st1Var;
        this.a = a87Var;
        this.b = sr6Var;
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        xt1 xt1Var = this.c.a;
        a87 a87Var = this.a;
        a87Var.q = true;
        sr6 sr6Var = this.b;
        if (sr6Var.h == null && !sr6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = a87Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            xt1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new pl(this, a87Var, (byte) 17));
            return;
        }
        ov1 ov1Var = xt1Var.R;
        qt1 qt1Var = new qt1(a87Var, (byte) 0);
        xn5 parentLayout = ov1Var.getParentLayout();
        int currentAccount = ov1Var.getCurrentAccount();
        zq5 zq5Var = new zq5(0, true, true);
        zq5Var.a = ov1Var;
        zq5Var.s(sr6Var);
        zq5Var.b = new zm(currentAccount, qt1Var, parentLayout, zq5Var);
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}
