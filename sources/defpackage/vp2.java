package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class vp2 extends xk8 {
    public final xp2 a;

    public vp2(xp2 xp2Var) {
        this.a = xp2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            xp2 xp2Var = this.a;
            TLRPC.Chat M0 = xp2Var.getMessagesController().M0(Long.valueOf(xp2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                xp2Var.x.getLocationInWindow(iArr);
                el8 el8Var = new el8();
                el8Var.b = iArr[0];
                el8Var.c = iArr[1];
                lf0 lf0Var = xp2Var.x;
                el8Var.d = lf0Var;
                ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                el8Var.a = imageReceiver;
                el8Var.f = -xp2Var.c;
                el8Var.e = imageReceiver.p();
                el8Var.g = -1L;
                el8Var.h = xp2Var.x.getImageReceiver().z();
                el8Var.k = 1.0f;
                el8Var.p = true;
                return el8Var;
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
