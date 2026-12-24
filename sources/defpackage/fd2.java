package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
public final class fd2 extends wt8 {
    public final jd2 a;

    public fd2(jd2 jd2Var) {
        this.a = jd2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().u0(true, true);
    }

    @Override
    public final defpackage.du8 M(defpackage.fi7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd2.M(fi7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):du8");
    }

    @Override
    public final boolean N() {
        jd2 jd2Var = this.a;
        long j = jd2Var.G0;
        if (j == 0) {
            return true;
        }
        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
        tLMethod_photos_updateProfilePhoto.bot = jd2Var.getMessagesController().r1(j);
        tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        jd2Var.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new ug(this, (byte) 12));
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
