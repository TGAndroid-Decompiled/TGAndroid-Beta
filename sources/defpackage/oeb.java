package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class oeb implements Runnable {
    public final byte a;
    public final qeb b;

    public oeb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qfb qfbVar = qebVar.a;
                jc1 jc1Var = qfbVar.D0;
                if (jc1Var != null) {
                    jc1Var.g(false);
                }
                if (qfbVar.R1 && qfbVar.S1 && qfbVar.C0 != null) {
                    qfbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(qfbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                qebVar.a.J(1, true);
                return;
            case 2:
                qebVar.a.J(1, true);
                return;
            default:
                qebVar.a.J(1, true);
                return;
        }
    }
}
