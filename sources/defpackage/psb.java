package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class psb implements Runnable {
    public final byte a;
    public final rsb b;

    public psb(rsb rsbVar, byte b) {
        this.a = b;
        this.b = rsbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rsb rsbVar = this.b;
        switch (b) {
            case 0:
                qtb qtbVar = rsbVar.a;
                le1 le1Var = qtbVar.G0;
                if (le1Var != null) {
                    le1Var.h(false);
                }
                if (qtbVar.U1 && qtbVar.V1 && qtbVar.F0 != null) {
                    qtbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(qtbVar.F0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                rsbVar.a.J(1, true);
                return;
            case 2:
                rsbVar.a.J(1, true);
                return;
            default:
                rsbVar.a.J(1, true);
                return;
        }
    }
}
