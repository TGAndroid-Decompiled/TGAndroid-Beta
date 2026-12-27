package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class jub implements Runnable {
    public final byte a;
    public final lub b;

    public jub(lub lubVar, byte b) {
        this.a = b;
        this.b = lubVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lub lubVar = this.b;
        switch (b) {
            case 0:
                lvb lvbVar = lubVar.a;
                ff1 ff1Var = lvbVar.G0;
                if (ff1Var != null) {
                    ff1Var.g(false);
                }
                if (lvbVar.U1 && lvbVar.V1 && lvbVar.F0 != null) {
                    lvbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(lvbVar.F0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                lubVar.a.J(1, true);
                return;
            case 2:
                lubVar.a.J(1, true);
                return;
            default:
                lubVar.a.J(1, true);
                return;
        }
    }
}
