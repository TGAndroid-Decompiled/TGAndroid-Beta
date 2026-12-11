package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ku1 extends nk8 {
    public final ca7 a;
    public final vt6 b;
    public final lu1 c;

    public ku1(lu1 lu1Var, ca7 ca7Var, vt6 vt6Var) {
        this.c = lu1Var;
        this.a = ca7Var;
        this.b = vt6Var;
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        qu1 qu1Var = this.c.a;
        ca7 ca7Var = this.a;
        ca7Var.q = true;
        vt6 vt6Var = this.b;
        if (vt6Var.h == null && !vt6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = ca7Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            qu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new jm(this, ca7Var, (byte) 17));
            return;
        }
        hw1 hw1Var = qu1Var.R;
        ju1 ju1Var = new ju1(ca7Var, (byte) 0);
        iq5 parentLayout = hw1Var.getParentLayout();
        int currentAccount = hw1Var.getCurrentAccount();
        lt5 lt5Var = new lt5(0, true, true);
        lt5Var.a = hw1Var;
        lt5Var.s(vt6Var);
        lt5Var.b = new zn(currentAccount, ju1Var, parentLayout, lt5Var);
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.jb.M(this.a, fileLocation, i, z, false);
    }
}
