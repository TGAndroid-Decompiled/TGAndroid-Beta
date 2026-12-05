package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eu1 extends ij8 {
    public final e97 a;
    public final ws6 b;
    public final fu1 c;

    public eu1(fu1 fu1Var, e97 e97Var, ws6 ws6Var) {
        this.c = fu1Var;
        this.a = e97Var;
        this.b = ws6Var;
    }

    @Override
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        ku1 ku1Var = this.c.a;
        e97 e97Var = this.a;
        e97Var.q = true;
        ws6 ws6Var = this.b;
        if (ws6Var.h == null && !ws6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = e97Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            ku1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new yl(this, e97Var, (byte) 17));
            return;
        }
        bw1 bw1Var = ku1Var.R;
        du1 du1Var = new du1(e97Var, (byte) 0);
        zo5 parentLayout = bw1Var.getParentLayout();
        int currentAccount = bw1Var.getCurrentAccount();
        bs5 bs5Var = new bs5(0, true, true);
        bs5Var.a = bw1Var;
        bs5Var.s(ws6Var);
        bs5Var.b = new nn(currentAccount, du1Var, parentLayout, bs5Var);
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}
