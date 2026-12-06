package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class v62 implements asa {
    public File a;
    public boolean b;
    public final nvb c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public v62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, nvb nvbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = nvbVar;
        this.d = frameLayout;
    }

    public final void a() {
        h72 h72Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (!chatAttachAlertPhotoLayout.E0 && (h72Var = chatAttachAlertPhotoLayout.e0) != null && h72Var.getCameraSession() != null) {
            if (shutterButton.getState() == bsa.b) {
                chatAttachAlertPhotoLayout.E0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
                shutterButton.a(bsa.a);
            } else if (!chatAttachAlertPhotoLayout.J0) {
                pvb.x(null, 2131749306, new h41(chatAttachAlertPhotoLayout.e0, this.c), null);
            } else {
                e eVar = b32Var.k1;
                if ((eVar instanceof gw1) && ((gw1) eVar).z()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = ul.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.e0.getCameraSession();
                if (!(b32Var.k1 instanceof gw1) && b32Var.Z1 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new t62(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
            }
        }
    }
}
