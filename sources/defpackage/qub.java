package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class qub implements Runnable {
    public final byte a;
    public final sub b;

    public qub(sub subVar, byte b) {
        this.a = b;
        this.b = subVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sub subVar = this.b;
        switch (b) {
            case 0:
                svb svbVar = subVar.a;
                lf1 lf1Var = svbVar.G0;
                if (lf1Var != null) {
                    lf1Var.g(false);
                }
                if (svbVar.U1 && svbVar.V1 && svbVar.F0 != null) {
                    svbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(svbVar.F0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                subVar.a.J(1, true);
                return;
            case 2:
                subVar.a.J(1, true);
                return;
            default:
                subVar.a.J(1, true);
                return;
        }
    }
}
