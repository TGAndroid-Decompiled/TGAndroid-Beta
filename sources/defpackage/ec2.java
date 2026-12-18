package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ec2 extends js8 {
    public final ic2 a;

    public ec2(ic2 ic2Var) {
        this.a = ic2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().u0(true, true);
    }

    @Override
    public final defpackage.qs8 M(defpackage.ug7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.M(ug7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):qs8");
    }

    @Override
    public final boolean N() {
        ic2 ic2Var = this.a;
        long j = ic2Var.F0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ic2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ic2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new uf(this, (byte) 12));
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
