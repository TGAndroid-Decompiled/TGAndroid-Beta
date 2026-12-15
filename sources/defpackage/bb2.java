package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bb2 extends sl8 {
    public final fb2 a;

    public bb2(fb2 fb2Var) {
        this.a = fb2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.zl8 M(defpackage.bb7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb2.M(bb7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):zl8");
    }

    @Override
    public final boolean N() {
        fb2 fb2Var = this.a;
        long j = fb2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = fb2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        fb2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new tf(this, (byte) 12));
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
