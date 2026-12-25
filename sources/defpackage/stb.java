package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class stb implements Runnable {
    public final byte a;
    public final utb b;

    public stb(utb utbVar, byte b) {
        this.a = b;
        this.b = utbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        utb utbVar = this.b;
        switch (b) {
            case 0:
                uub uubVar = utbVar.a;
                jf1 jf1Var = uubVar.G0;
                if (jf1Var != null) {
                    jf1Var.g(false);
                }
                if (uubVar.U1 && uubVar.V1 && uubVar.F0 != null) {
                    uubVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(uubVar.F0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                utbVar.a.J(1, true);
                return;
            case 2:
                utbVar.a.J(1, true);
                return;
            default:
                utbVar.a.J(1, true);
                return;
        }
    }
}
