package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e82 implements bl, eo9, zaf {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public e82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var = chatAttachAlertPhotoLayout.d;
                t42Var.B();
                t42Var.g3.J0(7, false, z, i, 0, 0L, t42Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var2 = chatAttachAlertPhotoLayout.d;
                t42Var2.B();
                t42Var2.g3.J0(4, true, z, i, 0, 0L, t42Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b92 b92Var = chatAttachAlertPhotoLayout.h0;
        if (b92Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            b92Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean e(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (!t42Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                n42 n42Var = t42Var.g3;
                if (n42Var != null) {
                    n42Var.J0(0, false, true, 0, 0, 0L, t42Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof uo8) {
                tp9 tp9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((uo8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                tp9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
