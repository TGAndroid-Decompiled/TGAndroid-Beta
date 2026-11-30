package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fo2 extends gg8 {
    public final ho2 a;

    public fo2(ho2 ho2Var) {
        this.a = ho2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            ho2 ho2Var = this.a;
            TLRPC.Chat M0 = ho2Var.getMessagesController().M0(Long.valueOf(ho2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                ho2Var.x.getLocationInWindow(iArr);
                ng8 ng8Var = new ng8();
                ng8Var.b = iArr[0];
                ng8Var.c = iArr[1];
                de0 de0Var = ho2Var.x;
                ng8Var.d = de0Var;
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                ng8Var.a = imageReceiver;
                ng8Var.f = -ho2Var.c;
                ng8Var.e = imageReceiver.p();
                ng8Var.g = -1L;
                ng8Var.h = ho2Var.x.getImageReceiver().z();
                ng8Var.k = 1.0f;
                ng8Var.p = true;
                return ng8Var;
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
