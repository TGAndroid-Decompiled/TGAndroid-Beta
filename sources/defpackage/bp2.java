package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class bp2 extends if8 {
    public final dp2 a;

    public bp2(dp2 dp2Var) {
        this.a = dp2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            dp2 dp2Var = this.a;
            TLRPC.Chat N0 = dp2Var.getMessagesController().N0(Long.valueOf(dp2Var.c));
            if (N0 == null || (chatPhoto = N0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                dp2Var.x.getLocationInWindow(iArr);
                pf8 pf8Var = new pf8();
                pf8Var.b = iArr[0];
                pf8Var.c = iArr[1];
                df0 df0Var = dp2Var.x;
                pf8Var.d = df0Var;
                ImageReceiver imageReceiver = df0Var.getImageReceiver();
                pf8Var.a = imageReceiver;
                pf8Var.f = -dp2Var.c;
                pf8Var.e = imageReceiver.p();
                pf8Var.g = -1L;
                pf8Var.h = dp2Var.x.getImageReceiver().z();
                pf8Var.k = 1.0f;
                pf8Var.p = true;
                return pf8Var;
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
