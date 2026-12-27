package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class l82 implements qhe {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final a92 e;

    public l82(r82 r82Var, boolean z, boolean z2, int i) {
        this.e = r82Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        a92 a92Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                t42 t42Var = ((t82) a92Var).b.d;
                if (t42Var != null) {
                    t42Var.P2 = true;
                }
                t42Var.g3.J0(7, true, this.b, this.d, 0, 0L, t42Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.s0();
                PhotoViewer.s0().B(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.s0();
                PhotoViewer.s0().S = false;
                PhotoViewer.s0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((r82) a92Var).c;
                t42 t42Var2 = chatAttachAlertPhotoLayout.d;
                t42Var2.x4 = true;
                t42Var2.P2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                n42 n42Var = t42Var2.g3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                n42Var.J0(i, true, this.c, this.d, 0, 0L, t42Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                t42Var2.V(true);
                PhotoViewer.s0();
                PhotoViewer.s0().B(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                return;
        }
    }

    public l82(t82 t82Var, boolean z, int i, boolean z2) {
        this.e = t82Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
