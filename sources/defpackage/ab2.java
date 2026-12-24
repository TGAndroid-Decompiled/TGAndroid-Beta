package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
public final class ab2 extends kn8 {
    public final eb2 a;

    public ab2(eb2 eb2Var) {
        this.a = eb2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().t0(true, true);
    }

    @Override
    public final defpackage.rn8 M(defpackage.fc7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab2.M(fc7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):rn8");
    }

    @Override
    public final boolean N() {
        eb2 eb2Var = this.a;
        long j = eb2Var.D0;
        if (j == 0) {
            return true;
        }
        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
        tLMethod_photos_updateProfilePhoto.bot = eb2Var.getMessagesController().q1(j);
        tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        eb2Var.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new tf(this, (byte) 12));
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
