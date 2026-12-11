package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class up2 extends nk8 {
    public final wp2 a;

    public up2(wp2 wp2Var) {
        this.a = wp2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            wp2 wp2Var = this.a;
            TLRPC.Chat M0 = wp2Var.getMessagesController().M0(Long.valueOf(wp2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                wp2Var.x.getLocationInWindow(iArr);
                vk8 vk8Var = new vk8();
                vk8Var.b = iArr[0];
                vk8Var.c = iArr[1];
                lf0 lf0Var = wp2Var.x;
                vk8Var.d = lf0Var;
                ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                vk8Var.a = imageReceiver;
                vk8Var.f = -wp2Var.c;
                vk8Var.e = imageReceiver.p();
                vk8Var.g = -1L;
                vk8Var.h = wp2Var.x.getImageReceiver().z();
                vk8Var.k = 1.0f;
                vk8Var.p = true;
                return vk8Var;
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
