package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j92 extends ye8 {
    public final m92 a;

    public j92(m92 m92Var) {
        this.a = m92Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.ff8 M(defpackage.y57 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j92.M(y57, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ff8");
    }

    @Override
    public final boolean N() {
        m92 m92Var = this.a;
        long j = m92Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = m92Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        m92Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xe(this, (byte) 12));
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
