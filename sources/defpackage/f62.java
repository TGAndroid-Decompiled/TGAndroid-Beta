package defpackage;

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class f62 implements Runnable {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public f62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                return;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.S0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                return;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.S0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                return;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.S.f();
                return;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.h0();
                return;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                dxa dxaVar = chatAttachAlertPhotoLayout.d.h2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.N.getPopupLayout();
                mxa menuOverlay = dxaVar.getMenuOverlay();
                if (menuOverlay != null && dxaVar.c.a[0] != null && dxaVar.getTitlesAlpha() > 0.0f) {
                    if (menuOverlay.e(dxaVar) && menuOverlay.I) {
                        menuOverlay.a(true);
                        return;
                    } else {
                        menuOverlay.f(dxaVar, null, popupLayout);
                        return;
                    }
                }
                return;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var = chatAttachAlertPhotoLayout.d;
                if (td.b(u22Var.k1.getParentActivity(), "android.permission.CAMERA") != 0) {
                    try {
                        u22Var.k1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                chatAttachAlertPhotoLayout.H0();
                return;
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.Q1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        u22Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        u22Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
