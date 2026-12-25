package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ms2 extends ws8 {
    public final os2 a;

    public ms2(os2 os2Var) {
        this.a = os2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().u0(true, true);
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            os2 os2Var = this.a;
            TLRPC.Chat O0 = os2Var.getMessagesController().O0(Long.valueOf(os2Var.c));
            if (O0 == null || (chatPhoto = O0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                os2Var.x.getLocationInWindow(iArr);
                dt8 dt8Var = new dt8();
                dt8Var.b = iArr[0];
                dt8Var.c = iArr[1];
                yg0 yg0Var = os2Var.x;
                dt8Var.d = yg0Var;
                ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                dt8Var.a = imageReceiver;
                dt8Var.f = -os2Var.c;
                dt8Var.e = imageReceiver.o();
                dt8Var.g = -1L;
                dt8Var.h = os2Var.x.getImageReceiver().y();
                dt8Var.k = 1.0f;
                dt8Var.p = true;
                return dt8Var;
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
