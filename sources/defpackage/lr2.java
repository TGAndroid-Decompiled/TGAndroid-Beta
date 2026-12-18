package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class lr2 extends js8 {
    public final nr2 a;

    public lr2(nr2 nr2Var) {
        this.a = nr2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().u0(true, true);
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            nr2 nr2Var = this.a;
            TLRPC.Chat M0 = nr2Var.getMessagesController().M0(Long.valueOf(nr2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                nr2Var.x.getLocationInWindow(iArr);
                qs8 qs8Var = new qs8();
                qs8Var.b = iArr[0];
                qs8Var.c = iArr[1];
                xf0 xf0Var = nr2Var.x;
                qs8Var.d = xf0Var;
                ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                qs8Var.a = imageReceiver;
                qs8Var.f = -nr2Var.c;
                qs8Var.e = imageReceiver.o();
                qs8Var.g = -1L;
                qs8Var.h = nr2Var.x.getImageReceiver().y();
                qs8Var.k = 1.0f;
                qs8Var.p = true;
                return qs8Var;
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
