package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class sp2 extends zm8 {
    public final up2 a;

    public sp2(up2 up2Var) {
        this.a = up2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().t0(true, true);
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            up2 up2Var = this.a;
            bxb O0 = up2Var.getMessagesController().O0(Long.valueOf(up2Var.c));
            if (O0 == null || (chatPhoto = O0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                up2Var.x.getLocationInWindow(iArr);
                gn8 gn8Var = new gn8();
                gn8Var.b = iArr[0];
                gn8Var.c = iArr[1];
                cg0 cg0Var = up2Var.x;
                gn8Var.d = cg0Var;
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                gn8Var.a = imageReceiver;
                gn8Var.f = -up2Var.c;
                gn8Var.e = imageReceiver.o();
                gn8Var.g = -1L;
                gn8Var.h = up2Var.x.getImageReceiver().y();
                gn8Var.k = 1.0f;
                gn8Var.p = true;
                return gn8Var;
            }
        }
        return null;
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.J.p(str, str2, z);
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
