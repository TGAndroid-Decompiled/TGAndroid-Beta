package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class t52 implements gj, gb9, f9d {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public t52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        p62 p62Var = chatAttachAlertPhotoLayout.e0;
        if (p62Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            p62Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.M0(true);
    }

    @Override
    public final boolean c(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (!j22Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                d22 d22Var = j22Var.d3;
                if (d22Var != null) {
                    d22Var.z0(0, false, true, 0, 0, 0L, j22Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof jc8) {
                zc9 zc9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((jc8) view).b();
                chatAttachAlertPhotoLayout.W = z2;
                zc9Var.d(i, view, z2);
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
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                j22Var.C();
                j22Var.d3.z0(7, false, z, i, 0, 0L, j22Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                j22Var2.C();
                j22Var2.d3.z0(4, true, z, i, 0, 0L, j22Var2.w0(), false, 0L);
                return;
        }
    }
}
