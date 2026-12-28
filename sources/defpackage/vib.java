package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class vib implements Runnable {
    public final byte a;
    public final xib b;

    public vib(xib xibVar, byte b) {
        this.a = b;
        this.b = xibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                xjb xjbVar = xibVar.a;
                wd1 wd1Var = xjbVar.G0;
                if (wd1Var != null) {
                    wd1Var.g(false);
                }
                if (xjbVar.U1 && xjbVar.V1 && xjbVar.F0 != null) {
                    xjbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(xjbVar.F0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                xibVar.a.J(1, true);
                return;
            case 2:
                xibVar.a.J(1, true);
                return;
            default:
                xibVar.a.J(1, true);
                return;
        }
    }
}
