package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class o72 implements ck, rm9, epd {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public o72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                d42 d42Var = chatAttachAlertPhotoLayout.d;
                d42Var.B();
                d42Var.g3.G0(7, false, z, i, 0, 0L, d42Var.v0(), false, 0L);
                return;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                d42Var2.B();
                d42Var2.g3.G0(4, true, z, i, 0, 0L, d42Var2.v0(), false, 0L);
                return;
        }
    }

    @Override
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        l82 l82Var = chatAttachAlertPhotoLayout.h0;
        if (l82Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            l82Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (!d42Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                x32 x32Var = d42Var.g3;
                if (x32Var != null) {
                    x32Var.G0(0, false, true, 0, 0, 0L, d42Var.v0(), false, 0L);
                }
                return true;
            } else if (view instanceof mn8) {
                go9 go9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((mn8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                go9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
