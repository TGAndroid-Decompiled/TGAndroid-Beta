package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mp2 extends bi8 {
    public final op2 a;

    public mp2(op2 op2Var) {
        this.a = op2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            op2 op2Var = this.a;
            TLRPC.Chat M0 = op2Var.getMessagesController().M0(Long.valueOf(op2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                op2Var.x.getLocationInWindow(iArr);
                ii8 ii8Var = new ii8();
                ii8Var.b = iArr[0];
                ii8Var.c = iArr[1];
                bf0 bf0Var = op2Var.x;
                ii8Var.d = bf0Var;
                ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                ii8Var.a = imageReceiver;
                ii8Var.f = -op2Var.c;
                ii8Var.e = imageReceiver.p();
                ii8Var.g = -1L;
                ii8Var.h = op2Var.x.getImageReceiver().z();
                ii8Var.k = 1.0f;
                ii8Var.p = true;
                return ii8Var;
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
