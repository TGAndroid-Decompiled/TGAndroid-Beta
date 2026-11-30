package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class eo2 extends ye8 {
    public final go2 a;

    public eo2(go2 go2Var) {
        this.a = go2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            go2 go2Var = this.a;
            TLRPC.Chat M0 = go2Var.getMessagesController().M0(Long.valueOf(go2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                go2Var.x.getLocationInWindow(iArr);
                ff8 ff8Var = new ff8();
                ff8Var.b = iArr[0];
                ff8Var.c = iArr[1];
                de0 de0Var = go2Var.x;
                ff8Var.d = de0Var;
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                ff8Var.a = imageReceiver;
                ff8Var.f = -go2Var.c;
                ff8Var.e = imageReceiver.p();
                ff8Var.g = -1L;
                ff8Var.h = go2Var.x.getImageReceiver().z();
                ff8Var.k = 1.0f;
                ff8Var.p = true;
                return ff8Var;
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
