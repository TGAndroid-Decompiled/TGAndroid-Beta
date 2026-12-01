package defpackage;

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s52 implements Runnable {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public s52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                hqa hqaVar = chatAttachAlertPhotoLayout.d.h2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.N.getPopupLayout();
                qqa menuOverlay = hqaVar.getMenuOverlay();
                if (menuOverlay != null && hqaVar.c.a[0] != null && hqaVar.getTitlesAlpha() > 0.0f) {
                    if (menuOverlay.e(hqaVar) && menuOverlay.I) {
                        menuOverlay.a(true);
                        return;
                    } else {
                        menuOverlay.f(hqaVar, null, popupLayout);
                        return;
                    }
                }
                return;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                if (qr.b(j22Var.k1.getParentActivity(), "android.permission.CAMERA") != 0) {
                    try {
                        j22Var.k1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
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
                    j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        j22Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        j22Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
