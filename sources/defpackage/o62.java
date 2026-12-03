package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class o62 implements qic {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final c72 e;

    public o62(u62 u62Var, boolean z, boolean z2, int i) {
        this.e = u62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        c72 c72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                x22 x22Var = ((w62) c72Var).b.d;
                if (x22Var != null) {
                    x22Var.M2 = true;
                }
                x22Var.d3.t0(7, true, this.b, this.d, 0, 0L, x22Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().z(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().P = false;
                PhotoViewer.r0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u62) c72Var).c;
                x22 x22Var2 = chatAttachAlertPhotoLayout.d;
                x22Var2.u4 = true;
                x22Var2.M2 = true;
                chatAttachAlertPhotoLayout.p0(false);
                r22 r22Var = x22Var2.d3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                r22Var.t0(i, true, this.c, this.d, 0, 0L, x22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                x22Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().z(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
        }
    }

    public o62(w62 w62Var, boolean z, int i, boolean z2) {
        this.e = w62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
