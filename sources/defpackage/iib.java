package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class iib implements Runnable {
    public final byte a;
    public final kib b;

    public iib(kib kibVar, byte b) {
        this.a = b;
        this.b = kibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                kjb kjbVar = kibVar.a;
                md1 md1Var = kjbVar.D0;
                if (md1Var != null) {
                    md1Var.g(false);
                }
                if (kjbVar.R1 && kjbVar.S1 && kjbVar.C0 != null) {
                    kjbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(kjbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                kibVar.a.J(1, true);
                return;
            case 2:
                kibVar.a.J(1, true);
                return;
            default:
                kibVar.a.J(1, true);
                return;
        }
    }
}
