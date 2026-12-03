package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class lgb implements Runnable {
    public final byte a;
    public final ngb b;

    public lgb(ngb ngbVar, byte b) {
        this.a = b;
        this.b = ngbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                nhb nhbVar = ngbVar.a;
                gd1 gd1Var = nhbVar.D0;
                if (gd1Var != null) {
                    gd1Var.g(false);
                }
                if (nhbVar.R1 && nhbVar.S1 && nhbVar.C0 != null) {
                    nhbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(nhbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                ngbVar.a.J(1, true);
                return;
            case 2:
                ngbVar.a.J(1, true);
                return;
            default:
                ngbVar.a.J(1, true);
                return;
        }
    }
}
