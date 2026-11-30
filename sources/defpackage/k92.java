package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k92 extends gg8 {
    public final n92 a;

    public k92(n92 n92Var) {
        this.a = n92Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.ng8 M(defpackage.a77 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k92.M(a77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ng8");
    }

    @Override
    public final boolean N() {
        n92 n92Var = this.a;
        long j = n92Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = n92Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        n92Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ye(this, (byte) 12));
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
