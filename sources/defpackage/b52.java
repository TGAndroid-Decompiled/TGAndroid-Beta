package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b52 implements qk, hb9, tcg {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public b52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                s12 s12Var = chatAttachAlertPhotoLayout.d;
                s12Var.B();
                s12Var.g3.l1(7, false, z, i, 0, 0L, s12Var.v0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                s12 s12Var2 = chatAttachAlertPhotoLayout.d;
                s12Var2.B();
                s12Var2.g3.l1(4, true, z, i, 0, 0L, s12Var2.v0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x52 x52Var = chatAttachAlertPhotoLayout.h0;
        if (x52Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            x52Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean f(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (!s12Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                m12 m12Var = s12Var.g3;
                if (m12Var != null) {
                    m12Var.l1(0, false, true, 0, 0, 0L, s12Var.v0(), false, 0L);
                }
                return true;
            } else if (view instanceof id8) {
                vc9 vc9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((id8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                vc9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
