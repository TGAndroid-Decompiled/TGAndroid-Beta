package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class l52 implements gna {
    public File a;
    public boolean b;
    public final wue c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public l52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, wue wueVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = wueVar;
        this.d = frameLayout;
    }

    public final void a() {
        x52 x52Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (!chatAttachAlertPhotoLayout.H0 && (x52Var = chatAttachAlertPhotoLayout.h0) != null && x52Var.getCameraSession() != null) {
            if (shutterButton.getState() == hna.b) {
                chatAttachAlertPhotoLayout.K0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
                shutterButton.a(hna.a);
            } else if (!chatAttachAlertPhotoLayout.M0) {
                loa.v(null, 2131749201, new j41(chatAttachAlertPhotoLayout.h0, this.c), null);
            } else {
                e eVar = s12Var.n1;
                if ((eVar instanceof wu1) && ((wu1) eVar).B()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = pm.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.h0.getCameraSession();
                if (!(s12Var.n1 instanceof wu1) && s12Var.c2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new j52(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
            }
        }
    }
}
