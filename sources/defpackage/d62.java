package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class d62 implements npa {
    public File a;
    public boolean b;
    public final vsb c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public d62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, vsb vsbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = vsbVar;
        this.d = frameLayout;
    }

    public final void a() {
        p62 p62Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (!chatAttachAlertPhotoLayout.E0 && (p62Var = chatAttachAlertPhotoLayout.e0) != null && p62Var.getCameraSession() != null) {
            if (shutterButton.getState() == opa.b) {
                chatAttachAlertPhotoLayout.E0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
                shutterButton.a(opa.a);
            } else if (!chatAttachAlertPhotoLayout.J0) {
                ksb.y(null, 2131749305, new p31(chatAttachAlertPhotoLayout.e0, this.c), null);
            } else {
                e eVar = j22Var.k1;
                if ((eVar instanceof ov1) && ((ov1) eVar).y()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = gl.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.e0.getCameraSession();
                if (!(j22Var.k1 instanceof ov1) && j22Var.Z1 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new b62(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
            }
        }
    }
}
