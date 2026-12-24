package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
public final class cu1 extends kn8 {
    public final fc7 a;
    public final xv6 b;
    public final du1 c;

    public cu1(du1 du1Var, fc7 fc7Var, xv6 xv6Var) {
        this.c = du1Var;
        this.a = fc7Var;
        this.b = xv6Var;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        iu1 iu1Var = this.c.a;
        fc7 fc7Var = this.a;
        fc7Var.q = true;
        xv6 xv6Var = this.b;
        if (xv6Var.h == null && !xv6Var.b) {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = fc7Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            iu1Var.R.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new km(this, fc7Var, (byte) 17));
            return;
        }
        zv1 zv1Var = iu1Var.R;
        bu1 bu1Var = new bu1(fc7Var, (byte) 0);
        tr5 parentLayout = zv1Var.getParentLayout();
        int currentAccount = zv1Var.getCurrentAccount();
        vu5 vu5Var = new vu5(0, true, true);
        vu5Var.a = zv1Var;
        vu5Var.s(xv6Var);
        vu5Var.b = new ao(currentAccount, bu1Var, parentLayout, vu5Var);
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.kb.M(this.a, fileLocation, i, z, false);
    }
}
