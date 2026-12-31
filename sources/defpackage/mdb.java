package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class mdb implements Runnable {
    public final byte a;
    public final odb b;

    public mdb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                neb nebVar = odbVar.a;
                n39 n39Var = nebVar.G0;
                if (n39Var != null) {
                    n39Var.f(false);
                }
                if (nebVar.U1 && nebVar.V1 && nebVar.F0 != null) {
                    nebVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(nebVar.F0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                odbVar.a.J(1, true);
                return;
            case 2:
                odbVar.a.J(1, true);
                return;
            default:
                odbVar.a.J(1, true);
                return;
        }
    }
}
