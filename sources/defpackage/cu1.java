package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cu1 extends if8 {
    public final s67 a;
    public final lq6 b;
    public final du1 c;

    public cu1(du1 du1Var, s67 s67Var, lq6 lq6Var) {
        this.c = du1Var;
        this.a = s67Var;
        this.b = lq6Var;
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        iu1 iu1Var = this.c.a;
        s67 s67Var = this.a;
        s67Var.q = true;
        lq6 lq6Var = this.b;
        if (lq6Var.h == null && !lq6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = s67Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            iu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new qm(this, s67Var, (byte) 17));
            return;
        }
        zv1 zv1Var = iu1Var.R;
        bu1 bu1Var = new bu1(s67Var, (byte) 0);
        qm5 parentLayout = zv1Var.getParentLayout();
        int currentAccount = zv1Var.getCurrentAccount();
        up5 up5Var = new up5(0, true, true);
        up5Var.a = zv1Var;
        up5Var.s(lq6Var);
        up5Var.b = new ao(currentAccount, bu1Var, parentLayout, up5Var);
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.eb.M(this.a, fileLocation, i, z, false);
    }
}
