package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eu1 extends ai8 {
    public final s87 a;
    public final ks6 b;
    public final fu1 c;

    public eu1(fu1 fu1Var, s87 s87Var, ks6 ks6Var) {
        this.c = fu1Var;
        this.a = s87Var;
        this.b = ks6Var;
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        ku1 ku1Var = this.c.a;
        s87 s87Var = this.a;
        s87Var.q = true;
        ks6 ks6Var = this.b;
        if (ks6Var.h == null && !ks6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = s87Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            ku1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xl(this, s87Var, (byte) 17));
            return;
        }
        bw1 bw1Var = ku1Var.R;
        du1 du1Var = new du1(s87Var, (byte) 0);
        qo5 parentLayout = bw1Var.getParentLayout();
        int currentAccount = bw1Var.getCurrentAccount();
        sr5 sr5Var = new sr5(0, true, true);
        sr5Var.a = bw1Var;
        sr5Var.s(ks6Var);
        sr5Var.b = new mn(currentAccount, du1Var, parentLayout, sr5Var);
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}
