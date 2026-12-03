package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fu1 extends bi8 {
    public final u87 a;
    public final ms6 b;
    public final gu1 c;

    public fu1(gu1 gu1Var, u87 u87Var, ms6 ms6Var) {
        this.c = gu1Var;
        this.a = u87Var;
        this.b = ms6Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        lu1 lu1Var = this.c.a;
        u87 u87Var = this.a;
        u87Var.q = true;
        ms6 ms6Var = this.b;
        if (ms6Var.h == null && !ms6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = u87Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            lu1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new yl(this, u87Var, (byte) 17));
            return;
        }
        cw1 cw1Var = lu1Var.R;
        eu1 eu1Var = new eu1(u87Var, (byte) 0);
        so5 parentLayout = cw1Var.getParentLayout();
        int currentAccount = cw1Var.getCurrentAccount();
        ur5 ur5Var = new ur5(0, true, true);
        ur5Var.a = cw1Var;
        ur5Var.s(ms6Var);
        ur5Var.b = new nn(currentAccount, eu1Var, parentLayout, ur5Var);
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.fb.M(this.a, fileLocation, i, z, false);
    }
}
