package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ft1 extends gg8 {
    public final a77 a;
    public final uq6 b;
    public final gt1 c;

    public ft1(gt1 gt1Var, a77 a77Var, uq6 uq6Var) {
        this.c = gt1Var;
        this.a = a77Var;
        this.b = uq6Var;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        lt1 lt1Var = this.c.a;
        a77 a77Var = this.a;
        a77Var.q = true;
        uq6 uq6Var = this.b;
        if (uq6Var.h == null && !uq6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = a77Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            lt1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ql(this, a77Var, (byte) 17));
            return;
        }
        cv1 cv1Var = lt1Var.R;
        et1 et1Var = new et1(a77Var, (byte) 0);
        zm5 parentLayout = cv1Var.getParentLayout();
        int currentAccount = cv1Var.getCurrentAccount();
        cq5 cq5Var = new cq5(0, true, true);
        cq5Var.a = cv1Var;
        cq5Var.s(uq6Var);
        cq5Var.b = new an(currentAccount, et1Var, parentLayout, cq5Var);
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}
