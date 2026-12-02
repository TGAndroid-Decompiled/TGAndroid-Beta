package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class q62 implements hqa {
    public File a;
    public boolean b;
    public final stb c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public q62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, stb stbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = stbVar;
        this.d = frameLayout;
    }

    public final void a() {
        c72 c72Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (!chatAttachAlertPhotoLayout.E0 && (c72Var = chatAttachAlertPhotoLayout.e0) != null && c72Var.getCameraSession() != null) {
            if (shutterButton.getState() == iqa.b) {
                chatAttachAlertPhotoLayout.E0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
                shutterButton.a(iqa.a);
            } else if (!chatAttachAlertPhotoLayout.J0) {
                utb.x(null, 2131749305, new b41(chatAttachAlertPhotoLayout.e0, this.c), null);
            } else {
                e eVar = w22Var.k1;
                if ((eVar instanceof bw1) && ((bw1) eVar).y()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = ol.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.e0.getCameraSession();
                if (!(w22Var.k1 instanceof bw1) && w22Var.Z1 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new o62(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
            }
        }
    }
}
