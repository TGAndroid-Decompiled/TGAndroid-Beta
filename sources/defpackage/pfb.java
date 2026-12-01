package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class pfb implements Runnable {
    public final byte a;
    public final rfb b;

    public pfb(rfb rfbVar, byte b) {
        this.a = b;
        this.b = rfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rgb rgbVar = rfbVar.a;
                uc1 uc1Var = rgbVar.D0;
                if (uc1Var != null) {
                    uc1Var.g(false);
                }
                if (rgbVar.R1 && rgbVar.S1 && rgbVar.C0 != null) {
                    rgbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(rgbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                rfbVar.a.J(1, true);
                return;
            case 2:
                rfbVar.a.J(1, true);
                return;
            default:
                rfbVar.a.J(1, true);
                return;
        }
    }
}
