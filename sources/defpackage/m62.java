package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class m62 implements ubf {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final b72 e;

    public m62(s62 s62Var, boolean z, boolean z2, int i) {
        this.e = s62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        b72 b72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                w22 w22Var = ((u62) b72Var).b.d;
                if (w22Var != null) {
                    w22Var.P2 = true;
                }
                w22Var.g3.r1(7, true, this.b, this.d, 0, 0L, w22Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.s0();
                PhotoViewer.s0().A(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.s0();
                PhotoViewer.s0().S = false;
                PhotoViewer.s0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s62) b72Var).c;
                w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                w22Var2.x4 = true;
                w22Var2.P2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                q22 q22Var = w22Var2.g3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                q22Var.r1(i, true, this.c, this.d, 0, 0L, w22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                w22Var2.W(true);
                PhotoViewer.s0();
                PhotoViewer.s0().A(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                return;
        }
    }

    public m62(u62 u62Var, boolean z, int i, boolean z2) {
        this.e = u62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
