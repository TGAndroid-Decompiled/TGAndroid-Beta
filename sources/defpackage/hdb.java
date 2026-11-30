package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class hdb implements Runnable {
    public final byte a;
    public final jdb b;

    public hdb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jeb jebVar = jdbVar.a;
                v09 v09Var = jebVar.D0;
                if (v09Var != null) {
                    v09Var.f(false);
                }
                if (jebVar.R1 && jebVar.S1 && jebVar.C0 != null) {
                    jebVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(jebVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                jdbVar.a.J(1, true);
                return;
            case 2:
                jdbVar.a.J(1, true);
                return;
            default:
                jdbVar.a.J(1, true);
                return;
        }
    }
}
