package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class lkb implements Runnable {
    public final byte a;
    public final nkb b;

    public lkb(nkb nkbVar, byte b) {
        this.a = b;
        this.b = nkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                nlb nlbVar = nkbVar.a;
                ud1 ud1Var = nlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (nlbVar.R1 && nlbVar.S1 && nlbVar.C0 != null) {
                    nlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(nlbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                nkbVar.a.J(1, true);
                return;
            case 2:
                nkbVar.a.J(1, true);
                return;
            default:
                nkbVar.a.J(1, true);
                return;
        }
    }
}
