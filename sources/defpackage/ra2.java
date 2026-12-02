package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ra2 extends bi8 {
    public final ua2 a;

    public ra2(ua2 ua2Var) {
        this.a = ua2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.ii8 M(defpackage.t87 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra2.M(t87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ii8");
    }

    @Override
    public final boolean N() {
        ua2 ua2Var = this.a;
        long j = ua2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ua2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ua2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ff(this, (byte) 12));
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
