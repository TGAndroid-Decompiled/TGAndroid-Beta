package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class j82 implements cl, kn9, kqd {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public j82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                y42 y42Var = chatAttachAlertPhotoLayout.d;
                y42Var.C();
                y42Var.g3.I0(7, false, z, i, 0, 0L, y42Var.w0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                y42 y42Var2 = chatAttachAlertPhotoLayout.d;
                y42Var2.C();
                y42Var2.g3.I0(4, true, z, i, 0, 0L, y42Var2.w0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        g92 g92Var = chatAttachAlertPhotoLayout.h0;
        if (g92Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            g92Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (!y42Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                s42 s42Var = y42Var.g3;
                if (s42Var != null) {
                    s42Var.I0(0, false, true, 0, 0, 0L, y42Var.w0(), false, 0L);
                }
                return true;
            } else if (view instanceof yn8) {
                zo9 zo9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((yn8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                zo9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
