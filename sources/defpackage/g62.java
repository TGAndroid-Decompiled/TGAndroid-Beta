package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g62 implements oj, cc9, iad {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public g62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        c72 c72Var = chatAttachAlertPhotoLayout.e0;
        if (c72Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            c72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.M0(true);
    }

    @Override
    public final boolean c(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (!w22Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                q22 q22Var = w22Var.d3;
                if (q22Var != null) {
                    q22Var.t0(0, false, true, 0, 0, 0L, w22Var.w0(), false, 0L);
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
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                w22Var.B();
                w22Var.d3.t0(7, false, z, i, 0, 0L, w22Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                w22Var2.B();
                w22Var2.d3.t0(4, true, z, i, 0, 0L, w22Var2.w0(), false, 0L);
                return;
        }
    }
}
