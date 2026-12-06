package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qp2 extends qj8 {
    public final sp2 a;

    public qp2(sp2 sp2Var) {
        this.a = sp2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            sp2 sp2Var = this.a;
            TLRPC.Chat M0 = sp2Var.getMessagesController().M0(Long.valueOf(sp2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                sp2Var.x.getLocationInWindow(iArr);
                xj8 xj8Var = new xj8();
                xj8Var.b = iArr[0];
                xj8Var.c = iArr[1];
                gf0 gf0Var = sp2Var.x;
                xj8Var.d = gf0Var;
                ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                xj8Var.a = imageReceiver;
                xj8Var.f = -sp2Var.c;
                xj8Var.e = imageReceiver.p();
                xj8Var.g = -1L;
                xj8Var.h = sp2Var.x.getImageReceiver().z();
                xj8Var.k = 1.0f;
                xj8Var.p = true;
                return xj8Var;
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
