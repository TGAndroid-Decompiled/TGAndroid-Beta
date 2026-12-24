package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class n62 implements cqc {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final c72 e;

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
        c72 c72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                u22 u22Var = ((v62) c72Var).b.d;
                if (u22Var != null) {
                    u22Var.M2 = true;
                }
                u22Var.d3.E0(7, true, this.b, this.d, 0, 0L, u22Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.R1.clear();
                ChatAttachAlertPhotoLayout.T1.clear();
                hashMap.clear();
                PhotoViewer.s0();
                PhotoViewer.s0().C(PhotoViewer.s0().Q, false);
                PhotoViewer.s0().v2 = true;
                return;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.s0();
                PhotoViewer.s0().P = false;
                PhotoViewer.s0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t62) c72Var).c;
                u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                u22Var2.u4 = true;
                u22Var2.M2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                o22 o22Var = u22Var2.d3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                o22Var.E0(i, true, this.c, this.d, 0, 0L, u22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.R1.clear();
                ChatAttachAlertPhotoLayout.T1.clear();
                ChatAttachAlertPhotoLayout.S1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                u22Var2.V(true);
                PhotoViewer.s0();
                PhotoViewer.s0().C(PhotoViewer.s0().Q, false);
                PhotoViewer.s0().v2 = true;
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
