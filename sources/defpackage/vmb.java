package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class vmb implements Runnable {
    public final byte a;
    public final xmb b;

    public vmb(xmb xmbVar, byte b) {
        this.a = b;
        this.b = xmbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xmb xmbVar = this.b;
        switch (b) {
            case 0:
                xnb xnbVar = xmbVar.a;
                rd1 rd1Var = xnbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (xnbVar.R1 && xnbVar.S1 && xnbVar.C0 != null) {
                    xnbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(xnbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                xmbVar.a.J(1, true);
                return;
            case 2:
                xmbVar.a.J(1, true);
                return;
            default:
                xmbVar.a.J(1, true);
                return;
        }
    }
}
