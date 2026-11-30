package defpackage;

import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class m52 implements cna {
    public File a;
    public boolean b;
    public final kqb c;
    public final ex0 d;
    public final ChatAttachAlertPhotoLayout e;

    public m52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, kqb kqbVar, ex0 ex0Var) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = kqbVar;
        this.d = ex0Var;
    }

    public final void a() {
        x52 x52Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.l0;
        if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.getCameraSession() != null) {
            if (shutterButton.getState() == dna.b) {
                chatAttachAlertPhotoLayout.n0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.Q.getCameraSession(), false);
                shutterButton.a(dna.a);
            } else if (!chatAttachAlertPhotoLayout.y0) {
                mqb.x(null, 2131749305, new e31(chatAttachAlertPhotoLayout.Q, this.c), null);
            } else {
                e eVar = s12Var.Z1;
                if ((eVar instanceof cv1) && ((cv1) eVar).y()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = gl.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.Q.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.Q.getCameraSession();
                if (!(s12Var.Z1 instanceof cv1) && s12Var.N2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.t0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.Q.getCameraSessionObject(), new k52(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.Q.startTakePictureAnimation(true);
            }
        }
    }
}
