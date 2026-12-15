package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class vkb implements Runnable {
    public final byte a;
    public final xkb b;

    public vkb(xkb xkbVar, byte b) {
        this.a = b;
        this.b = xkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xkb xkbVar = this.b;
        switch (b) {
            case 0:
                xlb xlbVar = xkbVar.a;
                ud1 ud1Var = xlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (xlbVar.R1 && xlbVar.S1 && xlbVar.C0 != null) {
                    xlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(xlbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                xkbVar.a.J(1, true);
                return;
            case 2:
                xkbVar.a.J(1, true);
                return;
            default:
                xkbVar.a.J(1, true);
                return;
        }
    }
}
