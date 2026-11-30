package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ft1 extends ye8 {
    public final y57 a;
    public final rp6 b;
    public final gt1 c;

    public ft1(gt1 gt1Var, y57 y57Var, rp6 rp6Var) {
        this.c = gt1Var;
        this.a = y57Var;
        this.b = rp6Var;
    }

    @Override
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        lt1 lt1Var = this.c.a;
        y57 y57Var = this.a;
        y57Var.q = true;
        rp6 rp6Var = this.b;
        if (rp6Var.h == null && !rp6Var.b) {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tL_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = y57Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            lt1Var.R.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new pl(this, y57Var, (byte) 17));
            return;
        }
        cv1 cv1Var = lt1Var.R;
        et1 et1Var = new et1(y57Var, (byte) 0);
        vl5 parentLayout = cv1Var.getParentLayout();
        int currentAccount = cv1Var.getCurrentAccount();
        yo5 yo5Var = new yo5(0, true, true);
        yo5Var.a = cv1Var;
        yo5Var.s(rp6Var);
        yo5Var.b = new zm(currentAccount, et1Var, parentLayout, yo5Var);
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.R.eb.M(this.a, fileLocation, i, z, false);
    }
}
