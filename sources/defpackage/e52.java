package defpackage;

import android.os.Build;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e52 implements Runnable {
    public final byte a;
    public final ChatAttachAlertPhotoLayout b;

    public e52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.b.c.removeView(chatAttachAlertPhotoLayout.Q);
                chatAttachAlertPhotoLayout.Q = null;
                return;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.x.setVisibility(8);
                return;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.x0(false);
                chatAttachAlertPhotoLayout.o0 = null;
                return;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.x0(false);
                chatAttachAlertPhotoLayout.o0 = null;
                return;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.H.f();
                return;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.S();
                return;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.x1;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (rr.b(s12Var.Z1.getParentActivity(), "android.permission.CAMERA") != 0) {
                    try {
                        s12Var.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                chatAttachAlertPhotoLayout.m0();
                return;
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.x1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                    if (i >= 33) {
                        s12Var2.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        s12Var2.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
