package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class p62 implements yta {
    public File a;
    public boolean b;
    public final ule c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public p62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, ule uleVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = uleVar;
        this.d = frameLayout;
    }

    public final void a() {
        c72 c72Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (!chatAttachAlertPhotoLayout.H0 && (c72Var = chatAttachAlertPhotoLayout.h0) != null && c72Var.getCameraSession() != null) {
            if (shutterButton.getState() == zta.b) {
                chatAttachAlertPhotoLayout.K0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
                shutterButton.a(zta.a);
            } else if (!chatAttachAlertPhotoLayout.M0) {
                mob.w(null, 2131749201, new v41(chatAttachAlertPhotoLayout.h0, this.c), null);
            } else {
                e eVar = w22Var.n1;
                if ((eVar instanceof yv1) && ((yv1) eVar).C()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = nm.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.h0.getCameraSession();
                if (!(w22Var.n1 instanceof yv1) && w22Var.c2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new n62(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
            }
        }
    }
}
