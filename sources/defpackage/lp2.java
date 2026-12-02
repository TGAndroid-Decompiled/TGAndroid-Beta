package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class lp2 extends bi8 {
    public final np2 a;

    public lp2(np2 np2Var) {
        this.a = np2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            np2 np2Var = this.a;
            TLRPC.Chat M0 = np2Var.getMessagesController().M0(Long.valueOf(np2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                np2Var.x.getLocationInWindow(iArr);
                ii8 ii8Var = new ii8();
                ii8Var.b = iArr[0];
                ii8Var.c = iArr[1];
                af0 af0Var = np2Var.x;
                ii8Var.d = af0Var;
                ImageReceiver imageReceiver = af0Var.getImageReceiver();
                ii8Var.a = imageReceiver;
                ii8Var.f = -np2Var.c;
                ii8Var.e = imageReceiver.p();
                ii8Var.g = -1L;
                ii8Var.h = np2Var.x.getImageReceiver().z();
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
