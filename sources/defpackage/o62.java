package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class o62 implements fsa {
    public File a;
    public boolean b;
    public final wie c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public o62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, wie wieVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = wieVar;
        this.d = frameLayout;
    }

    public final void a() {
        b72 b72Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (!chatAttachAlertPhotoLayout.H0 && (b72Var = chatAttachAlertPhotoLayout.h0) != null && b72Var.getCameraSession() != null) {
            if (shutterButton.getState() == gsa.b) {
                chatAttachAlertPhotoLayout.K0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
                shutterButton.a(gsa.a);
            } else if (!chatAttachAlertPhotoLayout.M0) {
                emb.w(null, 2131749201, new u41(chatAttachAlertPhotoLayout.h0, this.c), null);
            } else {
                e eVar = v22Var.n1;
                if ((eVar instanceof yv1) && ((yv1) eVar).C()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = nm.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.h0.getCameraSession();
                if (!(v22Var.n1 instanceof yv1) && v22Var.c2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new m62(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
            }
        }
    }
}
