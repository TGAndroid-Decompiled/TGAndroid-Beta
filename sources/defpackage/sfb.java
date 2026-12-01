package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class sfb implements Runnable {
    public final byte a;
    public final ufb b;

    public sfb(ufb ufbVar, byte b) {
        this.a = b;
        this.b = ufbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ugb ugbVar = ufbVar.a;
                uc1 uc1Var = ugbVar.D0;
                if (uc1Var != null) {
                    uc1Var.g(false);
                }
                if (ugbVar.R1 && ugbVar.S1 && ugbVar.C0 != null) {
                    ugbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(ugbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                ufbVar.a.J(1, true);
                return;
            case 2:
                ufbVar.a.J(1, true);
                return;
            default:
                ufbVar.a.J(1, true);
                return;
        }
    }
}
