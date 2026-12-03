package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h62 implements pj, cc9, had {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public h62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        d72 d72Var = chatAttachAlertPhotoLayout.e0;
        if (d72Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            d72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.M0(true);
    }

    @Override
    public final boolean c(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        if (!x22Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                r22 r22Var = x22Var.d3;
                if (r22Var != null) {
                    r22Var.t0(0, false, true, 0, 0, 0L, x22Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof dd8) {
                td9 td9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((dd8) view).b();
                chatAttachAlertPhotoLayout.W = z2;
                td9Var.d(i, view, z2);
            }
        }
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                x22 x22Var = chatAttachAlertPhotoLayout.d;
                x22Var.B();
                x22Var.d3.t0(7, false, z, i, 0, 0L, x22Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                x22 x22Var2 = chatAttachAlertPhotoLayout.d;
                x22Var2.B();
                x22Var2.d3.t0(4, true, z, i, 0, 0L, x22Var2.w0(), false, 0L);
                return;
        }
    }
}
