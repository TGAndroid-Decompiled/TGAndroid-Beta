package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class f62 implements ok, sg9, d5g {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public f62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                w22Var.B();
                w22Var.g3.r1(7, false, z, i, 0, 0L, w22Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                w22Var2.B();
                w22Var2.g3.r1(4, true, z, i, 0, 0L, w22Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        c72 c72Var = chatAttachAlertPhotoLayout.h0;
        if (c72Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            c72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean f(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (!w22Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                q22 q22Var = w22Var.g3;
                if (q22Var != null) {
                    q22Var.r1(0, false, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof ei8) {
                gi9 gi9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((ei8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                gi9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
