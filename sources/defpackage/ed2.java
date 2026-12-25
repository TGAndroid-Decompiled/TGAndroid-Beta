package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
public final class ed2 extends ws8 {
    public final id2 a;

    public ed2(id2 id2Var) {
        this.a = id2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().u0(true, true);
    }

    @Override
    public final defpackage.dt8 M(defpackage.qh7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed2.M(qh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):dt8");
    }

    @Override
    public final boolean N() {
        id2 id2Var = this.a;
        long j = id2Var.G0;
        if (j == 0) {
            return true;
        }
        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
        tLMethod_photos_updateProfilePhoto.bot = id2Var.getMessagesController().s1(j);
        tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        id2Var.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new ug(this, (byte) 12));
        return false;
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override
    public final int x() {
        return 1;
    }
}
