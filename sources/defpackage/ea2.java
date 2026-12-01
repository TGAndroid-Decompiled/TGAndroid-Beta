package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ea2 extends kh8 {
    public final ha2 a;

    public ea2(ha2 ha2Var) {
        this.a = ha2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.rh8 M(defpackage.a87 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea2.M(a87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):rh8");
    }

    @Override
    public final boolean N() {
        ha2 ha2Var = this.a;
        long j = ha2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ha2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ha2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xe(this, (byte) 12));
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
