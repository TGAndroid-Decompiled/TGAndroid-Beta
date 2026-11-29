package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class qdb implements Runnable {
    public final byte a;
    public final sdb b;

    public qdb(sdb sdbVar, byte b) {
        this.a = b;
        this.b = sdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                seb sebVar = sdbVar.a;
                d19 d19Var = sebVar.D0;
                if (d19Var != null) {
                    d19Var.f(false);
                }
                if (sebVar.R1 && sebVar.S1 && sebVar.C0 != null) {
                    sebVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(sebVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                sdbVar.a.J(1, true);
                return;
            case 2:
                sdbVar.a.J(1, true);
                return;
            default:
                sdbVar.a.J(1, true);
                return;
        }
    }
}
