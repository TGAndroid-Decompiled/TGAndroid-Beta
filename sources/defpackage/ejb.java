package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class ejb implements Runnable {
    public final byte a;
    public final gjb b;

    public ejb(gjb gjbVar, byte b) {
        this.a = b;
        this.b = gjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gjb gjbVar = this.b;
        switch (b) {
            case 0:
                gkb gkbVar = gjbVar.a;
                rd1 rd1Var = gkbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (gkbVar.R1 && gkbVar.S1 && gkbVar.C0 != null) {
                    gkbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(gkbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                gjbVar.a.J(1, true);
                return;
            case 2:
                gjbVar.a.J(1, true);
                return;
            default:
                gjbVar.a.J(1, true);
                return;
        }
    }
}
