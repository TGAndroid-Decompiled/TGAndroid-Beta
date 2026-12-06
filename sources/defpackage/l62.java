package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l62 implements vj, sd9, ccd {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public l62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                b32Var.C();
                b32Var.d3.C0(7, false, z, i, 0, 0L, b32Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                b32Var2.C();
                b32Var2.d3.C0(4, true, z, i, 0, 0L, b32Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        h72 h72Var = chatAttachAlertPhotoLayout.e0;
        if (h72Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            h72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.M0(true);
    }

    @Override
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (!b32Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                v22 v22Var = b32Var.d3;
                if (v22Var != null) {
                    v22Var.C0(0, false, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof se8) {
                if9 if9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((se8) view).b();
                chatAttachAlertPhotoLayout.W = z2;
                if9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
