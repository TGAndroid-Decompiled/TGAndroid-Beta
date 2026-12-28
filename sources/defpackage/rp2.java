package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rp2 extends hl8 {
    public final tp2 a;

    public rp2(tp2 tp2Var) {
        this.a = tp2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().t0(true, true);
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            tp2 tp2Var = this.a;
            tub O0 = tp2Var.getMessagesController().O0(Long.valueOf(tp2Var.c));
            if (O0 == null || (chatPhoto = O0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                tp2Var.x.getLocationInWindow(iArr);
                ol8 ol8Var = new ol8();
                ol8Var.b = iArr[0];
                ol8Var.c = iArr[1];
                cg0 cg0Var = tp2Var.x;
                ol8Var.d = cg0Var;
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                ol8Var.a = imageReceiver;
                ol8Var.f = -tp2Var.c;
                ol8Var.e = imageReceiver.o();
                ol8Var.g = -1L;
                ol8Var.h = tp2Var.x.getImageReceiver().y();
                ol8Var.k = 1.0f;
                ol8Var.p = true;
                return ol8Var;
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
