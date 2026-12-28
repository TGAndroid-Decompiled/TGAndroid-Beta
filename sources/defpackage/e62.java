package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e62 implements ok, af9, j1g {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public e62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                v22 v22Var = chatAttachAlertPhotoLayout.d;
                v22Var.B();
                v22Var.g3.r1(7, false, z, i, 0, 0L, v22Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                v22 v22Var2 = chatAttachAlertPhotoLayout.d;
                v22Var2.B();
                v22Var2.g3.r1(4, true, z, i, 0, 0L, v22Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b72 b72Var = chatAttachAlertPhotoLayout.h0;
        if (b72Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            b72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean f(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (!v22Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                p22 p22Var = v22Var.g3;
                if (p22Var != null) {
                    p22Var.r1(0, false, true, 0, 0, 0L, v22Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof lg8) {
                og9 og9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((lg8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                og9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
