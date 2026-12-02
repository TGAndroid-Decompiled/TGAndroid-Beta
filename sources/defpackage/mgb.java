package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class mgb implements Runnable {
    public final byte a;
    public final ogb b;

    public mgb(ogb ogbVar, byte b) {
        this.a = b;
        this.b = ogbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ogb ogbVar = this.b;
        switch (b) {
            case 0:
                ohb ohbVar = ogbVar.a;
                gd1 gd1Var = ohbVar.D0;
                if (gd1Var != null) {
                    gd1Var.g(false);
                }
                if (ohbVar.R1 && ohbVar.S1 && ohbVar.C0 != null) {
                    ohbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(ohbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                ogbVar.a.J(1, true);
                return;
            case 2:
                ogbVar.a.J(1, true);
                return;
            default:
                ogbVar.a.J(1, true);
                return;
        }
    }
}
