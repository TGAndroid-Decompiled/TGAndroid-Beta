package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class skb implements Runnable {
    public final byte a;
    public final ukb b;

    public skb(ukb ukbVar, byte b) {
        this.a = b;
        this.b = ukbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ukb ukbVar = this.b;
        switch (b) {
            case 0:
                ulb ulbVar = ukbVar.a;
                ud1 ud1Var = ulbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (ulbVar.R1 && ulbVar.S1 && ulbVar.C0 != null) {
                    ulbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(ulbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                ukbVar.a.J(1, true);
                return;
            case 2:
                ukbVar.a.J(1, true);
                return;
            default:
                ukbVar.a.J(1, true);
                return;
        }
    }
}
