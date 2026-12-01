package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class tfb implements Runnable {
    public final byte a;
    public final vfb b;

    public tfb(vfb vfbVar, byte b) {
        this.a = b;
        this.b = vfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vfb vfbVar = this.b;
        switch (b) {
            case 0:
                vgb vgbVar = vfbVar.a;
                uc1 uc1Var = vgbVar.D0;
                if (uc1Var != null) {
                    uc1Var.g(false);
                }
                if (vgbVar.R1 && vgbVar.S1 && vgbVar.C0 != null) {
                    vgbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(vgbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                vfbVar.a.J(1, true);
                return;
            case 2:
                vfbVar.a.J(1, true);
                return;
            default:
                vfbVar.a.J(1, true);
                return;
        }
    }
}
