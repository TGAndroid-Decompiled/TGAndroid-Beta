package defpackage;

import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class h62 implements lna {
    public File a;
    public boolean b;
    public final wqb c;
    public final dy0 d;
    public final ChatAttachAlertPhotoLayout e;

    public h62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, wqb wqbVar, dy0 dy0Var) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = wqbVar;
        this.d = dy0Var;
    }

    public final void a() {
        t62 t62Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.l0;
        if (!chatAttachAlertPhotoLayout.t0 && (t62Var = chatAttachAlertPhotoLayout.Q) != null && t62Var.getCameraSession() != null) {
            if (shutterButton.getState() == mna.b) {
                chatAttachAlertPhotoLayout.p0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.Q.getCameraSession(), false);
                shutterButton.a(mna.a);
            } else if (!chatAttachAlertPhotoLayout.y0) {
                yqb.x(null, 2131749281, new d41(chatAttachAlertPhotoLayout.Q, this.c), null);
            } else {
                e eVar = o22Var.Z1;
                if ((eVar instanceof zv1) && ((zv1) eVar).x()) {
                    z = true;
                } else {
                    z = false;
                }
                File q0 = hm.q0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.Q.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.Q.getCameraSession();
                if (!(o22Var.Z1 instanceof zv1) && o22Var.N2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.t0 = CameraController.getInstance().takePicture(q0, false, chatAttachAlertPhotoLayout.Q.getCameraSessionObject(), new f62(this, q0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.Q.startTakePictureAnimation(true);
            }
        }
    }
}
