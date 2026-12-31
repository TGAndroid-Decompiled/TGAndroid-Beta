package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class eo2 extends ei8 {
    public final go2 a;

    public eo2(go2 go2Var) {
        this.a = go2Var;
    }

    @Override
    public final void F() {
        this.a.x.getImageReceiver().t0(true, true);
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        wsb wsbVar;
        if (fileLocation != null) {
            go2 go2Var = this.a;
            iqb O0 = go2Var.getMessagesController().O0(Long.valueOf(go2Var.c));
            if (O0 == null || (wsbVar = O0.photo) == null || (fileLocation2 = wsbVar.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                go2Var.x.getLocationInWindow(iArr);
                li8 li8Var = new li8();
                li8Var.b = iArr[0];
                li8Var.c = iArr[1];
                wf0 wf0Var = go2Var.x;
                li8Var.d = wf0Var;
                ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                li8Var.a = imageReceiver;
                li8Var.f = -go2Var.c;
                li8Var.e = imageReceiver.o();
                li8Var.g = -1L;
                li8Var.h = go2Var.x.getImageReceiver().y();
                li8Var.k = 1.0f;
                li8Var.p = true;
                return li8Var;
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
