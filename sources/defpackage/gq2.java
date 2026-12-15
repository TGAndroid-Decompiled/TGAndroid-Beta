package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class gq2 extends ul8 {
    public final iq2 a;

    public gq2(iq2 iq2Var) {
        this.a = iq2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            iq2 iq2Var = this.a;
            TLRPC.Chat M0 = iq2Var.getMessagesController().M0(Long.valueOf(iq2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                iq2Var.x.getLocationInWindow(iArr);
                bm8 bm8Var = new bm8();
                bm8Var.b = iArr[0];
                bm8Var.c = iArr[1];
                mf0 mf0Var = iq2Var.x;
                bm8Var.d = mf0Var;
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                bm8Var.a = imageReceiver;
                bm8Var.f = -iq2Var.c;
                bm8Var.e = imageReceiver.p();
                bm8Var.g = -1L;
                bm8Var.h = iq2Var.x.getImageReceiver().z();
                bm8Var.k = 1.0f;
                bm8Var.p = true;
                return bm8Var;
            }
        }
        return null;
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.G.p(str, str2, z);
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final int x() {
        return 1;
    }
}
