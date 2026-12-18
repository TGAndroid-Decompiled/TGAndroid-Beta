package defpackage;

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class n72 implements Runnable {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public n72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                chatAttachAlertPhotoLayout.h0();
                return;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.T1;
                z2b z2bVar = chatAttachAlertPhotoLayout.d.k2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.Q.getPopupLayout();
                i3b menuOverlay = z2bVar.getMenuOverlay();
                if (menuOverlay != null && z2bVar.c.a[0] != null && z2bVar.getTitlesAlpha() > 0.0f) {
                    if (menuOverlay.e(z2bVar) && menuOverlay.L) {
                        menuOverlay.a(true);
                        return;
                    } else {
                        menuOverlay.f(z2bVar, null, popupLayout);
                        return;
                    }
                }
                return;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var = chatAttachAlertPhotoLayout.d;
                if (ud.b(d42Var.n1.getParentActivity(), "android.permission.CAMERA") != 0) {
                    try {
                        d42Var.n1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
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
                    d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        d42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        d42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
