package defpackage;

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l62 implements Runnable {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public l62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                return;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.T0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                return;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.T0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                return;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.S.f();
                return;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.i0();
                return;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.W1;
                eva evaVar = chatAttachAlertPhotoLayout.d.h2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.N.getPopupLayout();
                nva menuOverlay = evaVar.getMenuOverlay();
                if (menuOverlay != null && evaVar.c.a[0] != null && evaVar.getTitlesAlpha() > 0.0f) {
                    if (menuOverlay.e(evaVar) && menuOverlay.I) {
                        menuOverlay.a(true);
                        return;
                    } else {
                        menuOverlay.f(evaVar, null, popupLayout);
                        return;
                    }
                }
                return;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                if (td.b(b32Var.k1.getParentActivity(), "android.permission.CAMERA") != 0) {
                    try {
                        b32Var.k1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                chatAttachAlertPhotoLayout.I0();
                return;
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.W1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        b32Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        b32Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
