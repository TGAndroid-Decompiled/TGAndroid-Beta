package defpackage;

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e62 implements Runnable {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public e62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.Q.setVisibility(8);
                return;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.S0(false);
                chatAttachAlertPhotoLayout.C0 = null;
                return;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.S0(false);
                chatAttachAlertPhotoLayout.C0 = null;
                return;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V.f();
                return;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.i0();
                return;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.T1;
                gva gvaVar = chatAttachAlertPhotoLayout.d.k2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.Q.getPopupLayout();
                pva menuOverlay = gvaVar.getMenuOverlay();
                if (menuOverlay != null && gvaVar.c.a[0] != null && gvaVar.getTitlesAlpha() > 0.0f) {
                    if (menuOverlay.g(gvaVar) && menuOverlay.L) {
                        menuOverlay.a(true);
                        return;
                    } else {
                        menuOverlay.h(gvaVar, null, popupLayout);
                        return;
                    }
                }
                return;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.T1;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                if (pe.b(w22Var.n1.getParentActivity(), "android.permission.CAMERA") != 0) {
                    try {
                        w22Var.n1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                chatAttachAlertPhotoLayout.H0();
                return;
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.T1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        w22Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        w22Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
