package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class sv1 extends st8 {
    public final vh7 a;
    public final t17 b;
    public final tv1 c;

    public sv1(tv1 tv1Var, vh7 vh7Var, t17 t17Var) {
        this.c = tv1Var;
        this.a = vh7Var;
        this.b = t17Var;
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        zv1 zv1Var = this.c.a;
        vh7 vh7Var = this.a;
        vh7Var.q = true;
        t17 t17Var = this.b;
        if (t17Var.h == null && !t17Var.b) {
            ?? tLMethod = new TLMethod();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tLMethod.id = tL_inputPhoto;
            TLRPC.Photo photo = vh7Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            zv1Var.U.getConnectionsManager().sendRequest(tLMethod, new jn(this, vh7Var, (byte) 17));
            return;
        }
        rx1 rx1Var = zv1Var.U;
        rv1 rv1Var = new rv1(vh7Var, (byte) 0);
        yw5 parentLayout = rx1Var.getParentLayout();
        int currentAccount = rx1Var.getCurrentAccount();
        e06 e06Var = new e06(0, true, true);
        e06Var.a = rx1Var;
        e06Var.s(t17Var);
        e06Var.b = new ap(currentAccount, rv1Var, parentLayout, e06Var);
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.pb.M(this.a, fileLocation, i, z, false);
    }
}
