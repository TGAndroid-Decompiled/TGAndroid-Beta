package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class eq2 extends kn8 {
    public final gq2 a;

    public eq2(gq2 gq2Var) {
        this.a = gq2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().t0(true, true);
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            gq2 gq2Var = this.a;
            TLRPC.Chat M0 = gq2Var.getMessagesController().M0(Long.valueOf(gq2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                gq2Var.x.getLocationInWindow(iArr);
                rn8 rn8Var = new rn8();
                rn8Var.b = iArr[0];
                rn8Var.c = iArr[1];
                mf0 mf0Var = gq2Var.x;
                rn8Var.d = mf0Var;
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                rn8Var.a = imageReceiver;
                rn8Var.f = -gq2Var.c;
                rn8Var.e = imageReceiver.o();
                rn8Var.g = -1L;
                rn8Var.h = gq2Var.x.getImageReceiver().y();
                rn8Var.k = 1.0f;
                rn8Var.p = true;
                return rn8Var;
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
