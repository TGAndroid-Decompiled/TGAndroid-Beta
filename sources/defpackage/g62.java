package defpackage;

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g62 implements Runnable {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public g62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                return;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.M0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                return;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.M0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                return;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.S.f();
                return;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.g0();
                return;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.J1;
                bra braVar = chatAttachAlertPhotoLayout.d.h2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.N.getPopupLayout();
                kra menuOverlay = braVar.getMenuOverlay();
                if (menuOverlay != null && braVar.c.a[0] != null && braVar.getTitlesAlpha() > 0.0f) {
                    if (menuOverlay.e(braVar) && menuOverlay.I) {
                        menuOverlay.a(true);
                        return;
                    } else {
                        menuOverlay.f(braVar, null, popupLayout);
                        return;
                    }
                }
                return;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.J1;
                x22 x22Var = chatAttachAlertPhotoLayout.d;
                if (es.b(x22Var.k1.getParentActivity(), "android.permission.CAMERA") != 0) {
                    try {
                        x22Var.k1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                chatAttachAlertPhotoLayout.B0();
                return;
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.J1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    x22 x22Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        x22Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        x22Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
