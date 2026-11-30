package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class a52 implements hj, ha9, f8d {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public a52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x52 x52Var = chatAttachAlertPhotoLayout.Q;
        if (x52Var != null) {
            chatAttachAlertPhotoLayout.C0 = f;
            x52Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.x0(true);
    }

    @Override
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (!s12Var.Q2) {
            if (i == 0 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                q12 q12Var = s12Var.W3;
                if (q12Var != null) {
                    q12Var.H0(0, false, true, 0, 0, 0L, s12Var.b1(), false, 0L);
                }
                return true;
            } else if (view instanceof ib8) {
                yb9 yb9Var = chatAttachAlertPhotoLayout.J;
                boolean z2 = !((ib8) view).a();
                chatAttachAlertPhotoLayout.L = z2;
                yb9Var.d(i, view, z2);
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
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                s12Var.F0();
                s12Var.W3.H0(7, false, z, i, 0, 0L, s12Var.b1(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.x1;
                s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                s12Var2.F0();
                s12Var2.W3.H0(4, true, z, i, 0, 0L, s12Var2.b1(), false, 0L);
                return;
        }
    }
}
