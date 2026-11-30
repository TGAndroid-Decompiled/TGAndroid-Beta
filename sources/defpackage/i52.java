package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class i52 implements ngc {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final w52 e;

    public i52(o52 o52Var, boolean z, boolean z2, int i) {
        this.e = o52Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override
    public final void a(Object obj) {
        int i;
        byte b = this.a;
        w52 w52Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                s12 s12Var = ((q52) w52Var).b.b;
                if (s12Var != null) {
                    s12Var.F3 = true;
                }
                s12Var.W3.H0(7, true, this.b, this.d, 0, 0L, s12Var.b1(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.y1.clear();
                ChatAttachAlertPhotoLayout.A1.clear();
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((o52) w52Var).c;
                s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                s12Var2.s4 = true;
                s12Var2.F3 = true;
                chatAttachAlertPhotoLayout.c0(false);
                q12 q12Var = s12Var2.W3;
                boolean z = this.b;
                if (z) {
                    i = 4;
                } else {
                    i = 8;
                }
                q12Var.H0(i, true, this.c, this.d, 0, 0L, s12Var2.b1(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.y1.clear();
                ChatAttachAlertPhotoLayout.A1.clear();
                ChatAttachAlertPhotoLayout.z1.clear();
                chatAttachAlertPhotoLayout.H.f();
                chatAttachAlertPhotoLayout.w.f();
                s12Var2.a(true);
                PhotoViewer.r0();
                PhotoViewer.r0().z(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                return;
        }
    }

    public i52(q52 q52Var, boolean z, int i, boolean z2) {
        this.e = q52Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
