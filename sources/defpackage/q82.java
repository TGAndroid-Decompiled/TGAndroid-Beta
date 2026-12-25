package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class q82 implements cxc {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final f92 e;

    public q82(w82 w82Var, boolean z, boolean z2, int i) {
        this.e = w82Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        f92 f92Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                y42 y42Var = ((y82) f92Var).b.d;
                if (y42Var != null) {
                    y42Var.P2 = true;
                }
                y42Var.g3.I0(7, true, this.b, this.d, 0, 0L, y42Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().C(PhotoViewer.r0().T, false);
                PhotoViewer.r0().y2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().S = false;
                PhotoViewer.r0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w82) f92Var).c;
                y42 y42Var2 = chatAttachAlertPhotoLayout.d;
                y42Var2.x4 = true;
                y42Var2.P2 = true;
                chatAttachAlertPhotoLayout.q0(false);
                s42 s42Var = y42Var2.g3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                s42Var.I0(i, true, this.c, this.d, 0, 0L, y42Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                y42Var2.V(true);
                PhotoViewer.r0();
                PhotoViewer.r0().C(PhotoViewer.r0().T, false);
                PhotoViewer.r0().y2 = true;
                return;
        }
    }

    public q82(y82 y82Var, boolean z, int i, boolean z2) {
        this.e = y82Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
