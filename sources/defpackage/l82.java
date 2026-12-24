package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l82 implements cl, ko9, trd {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public l82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                a52 a52Var = chatAttachAlertPhotoLayout.d;
                a52Var.C();
                a52Var.g3.J0(7, false, z, i, 0, 0L, a52Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                a52Var2.C();
                a52Var2.g3.J0(4, true, z, i, 0, 0L, a52Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        i92 i92Var = chatAttachAlertPhotoLayout.h0;
        if (i92Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            i92Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (!a52Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                u42 u42Var = a52Var.g3;
                if (u42Var != null) {
                    u42Var.J0(0, false, true, 0, 0, 0L, a52Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof yo8) {
                zp9 zp9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((yo8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                zp9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
