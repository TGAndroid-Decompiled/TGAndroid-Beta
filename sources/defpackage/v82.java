package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class v82 implements m3b {
    public File a;
    public boolean b;
    public final h8c c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public v82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, h8c h8cVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = h8cVar;
        this.d = frameLayout;
    }

    public final void a() {
        i92 i92Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (!chatAttachAlertPhotoLayout.H0 && (i92Var = chatAttachAlertPhotoLayout.h0) != null && i92Var.getCameraSession() != null) {
            if (shutterButton.getState() == n3b.b) {
                chatAttachAlertPhotoLayout.K0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
                shutterButton.a(n3b.a);
            } else if (!chatAttachAlertPhotoLayout.M0) {
                xyb.v(null, 2131749198, new d61(chatAttachAlertPhotoLayout.h0, this.c), null);
            } else {
                e eVar = a52Var.n1;
                if ((eVar instanceof yx1) && ((yx1) eVar).B()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = cn.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.h0.getCameraSession();
                if (!(a52Var.n1 instanceof yx1) && a52Var.c2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new t82(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
            }
        }
    }
}
