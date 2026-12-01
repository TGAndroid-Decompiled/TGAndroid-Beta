package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class a62 implements vhc {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final o62 e;

    public a62(g62 g62Var, boolean z, boolean z2, int i) {
        this.e = g62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        o62 o62Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                j22 j22Var = ((i62) o62Var).b.d;
                if (j22Var != null) {
                    j22Var.M2 = true;
                }
                j22Var.d3.z0(7, true, this.b, this.d, 0, 0L, j22Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().A(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().P = false;
                PhotoViewer.r0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((g62) o62Var).c;
                j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                j22Var2.u4 = true;
                j22Var2.M2 = true;
                chatAttachAlertPhotoLayout.p0(false);
                d22 d22Var = j22Var2.d3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                d22Var.z0(i, true, this.c, this.d, 0, 0L, j22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                j22Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().A(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
        }
    }

    public a62(i62 i62Var, boolean z, int i, boolean z2) {
        this.e = i62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
