package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p62 implements bk, xe9, vcd {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public p62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                f32 f32Var = chatAttachAlertPhotoLayout.d;
                f32Var.C();
                f32Var.d3.x0(7, false, z, i, 0, 0L, f32Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                f32Var2.C();
                f32Var2.d3.x0(4, true, z, i, 0, 0L, f32Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        l72 l72Var = chatAttachAlertPhotoLayout.e0;
        if (l72Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            l72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.M0(true);
    }

    @Override
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (!f32Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                z22 z22Var = f32Var.d3;
                if (z22Var != null) {
                    z22Var.x0(0, false, true, 0, 0, 0L, f32Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof xf8) {
                mg9 mg9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((xf8) view).b();
                chatAttachAlertPhotoLayout.W = z2;
                mg9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
