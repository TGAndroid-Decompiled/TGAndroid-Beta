package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class t82 implements m2b {
    public File a;
    public boolean b;
    public final z6c c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public t82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, z6c z6cVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = z6cVar;
        this.d = frameLayout;
    }

    public final void a() {
        g92 g92Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (!chatAttachAlertPhotoLayout.H0 && (g92Var = chatAttachAlertPhotoLayout.h0) != null && g92Var.getCameraSession() != null) {
            if (shutterButton.getState() == n2b.b) {
                chatAttachAlertPhotoLayout.K0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
                shutterButton.a(n2b.a);
            } else if (!chatAttachAlertPhotoLayout.M0) {
                bxb.v(null, 2131749201, new b61(chatAttachAlertPhotoLayout.h0, this.c), null);
            } else {
                e eVar = y42Var.n1;
                if ((eVar instanceof wx1) && ((wx1) eVar).B()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = cn.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.h0.getCameraSession();
                if (!(y42Var.n1 instanceof wx1) && y42Var.c2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new r82(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
            }
        }
    }
}
