package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ga2 extends if8 {
    public final ja2 a;

    public ga2(ja2 ja2Var) {
        this.a = ja2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.pf8 M(defpackage.s67 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga2.M(s67, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):pf8");
    }

    @Override
    public final boolean N() {
        ja2 ja2Var = this.a;
        long j = ja2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ja2Var.getMessagesController().p1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ja2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new zf(this, (byte) 12));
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
