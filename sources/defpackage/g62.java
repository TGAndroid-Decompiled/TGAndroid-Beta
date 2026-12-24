package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g62 implements bk, rh9, did {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public g62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var = chatAttachAlertPhotoLayout.d;
                u22Var.C();
                u22Var.d3.E0(7, false, z, i, 0, 0L, u22Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                u22Var2.C();
                u22Var2.d3.E0(4, true, z, i, 0, 0L, u22Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        d72 d72Var = chatAttachAlertPhotoLayout.e0;
        if (d72Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            d72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean e(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (!u22Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
                o22 o22Var = u22Var.d3;
                if (o22Var != null) {
                    o22Var.E0(0, false, true, 0, 0, 0L, u22Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof li8) {
                gj9 gj9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((li8) view).d();
                chatAttachAlertPhotoLayout.W = z2;
                gj9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
