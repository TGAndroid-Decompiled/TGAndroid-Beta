package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class t62 implements xkc {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final h72 e;

    public t62(z62 z62Var, boolean z, boolean z2, int i) {
        this.e = z62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        h72 h72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                b32 b32Var = ((b72) h72Var).b.d;
                if (b32Var != null) {
                    b32Var.M2 = true;
                }
                b32Var.d3.D0(7, true, this.b, this.d, 0, 0L, b32Var.w0(), this.c, l.longValue());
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((z62) h72Var).c;
                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                b32Var2.u4 = true;
                b32Var2.M2 = true;
                chatAttachAlertPhotoLayout.p0(false);
                v22 v22Var = b32Var2.d3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                v22Var.D0(i, true, this.c, this.d, 0, 0L, b32Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                b32Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().A(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
        }
    }

    public t62(b72 b72Var, boolean z, int i, boolean z2) {
        this.e = b72Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
