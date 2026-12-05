package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class n62 implements fkc {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final b72 e;

    public n62(t62 t62Var, boolean z, boolean z2, int i) {
        this.e = t62Var;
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
                w22 w22Var = ((v62) b72Var).b.d;
                if (w22Var != null) {
                    w22Var.M2 = true;
                }
                w22Var.d3.u0(7, true, this.b, this.d, 0, 0L, w22Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().B(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().P = false;
                PhotoViewer.r0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t62) b72Var).c;
                w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                w22Var2.u4 = true;
                w22Var2.M2 = true;
                chatAttachAlertPhotoLayout.p0(false);
                q22 q22Var = w22Var2.d3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                q22Var.u0(i, true, this.c, this.d, 0, 0L, w22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                w22Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().B(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
        }
    }

    public n62(v62 v62Var, boolean z, int i, boolean z2) {
        this.e = v62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
