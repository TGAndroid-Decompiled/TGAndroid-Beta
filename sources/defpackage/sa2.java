package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sa2 extends bi8 {
    public final va2 a;

    public sa2(va2 va2Var) {
        this.a = va2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.ii8 M(defpackage.u87 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa2.M(u87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ii8");
    }

    @Override
    public final boolean N() {
        va2 va2Var = this.a;
        long j = va2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = va2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        va2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new gf(this, (byte) 12));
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
