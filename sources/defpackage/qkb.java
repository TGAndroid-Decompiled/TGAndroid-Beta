package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class qkb implements Runnable {
    public final byte a;
    public final skb b;

    public qkb(skb skbVar, byte b) {
        this.a = b;
        this.b = skbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        skb skbVar = this.b;
        switch (b) {
            case 0:
                rlb rlbVar = skbVar.a;
                w89 w89Var = rlbVar.G0;
                if (w89Var != null) {
                    w89Var.f(false);
                }
                if (rlbVar.U1 && rlbVar.V1 && rlbVar.F0 != null) {
                    rlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(rlbVar.F0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                skbVar.a.J(1, true);
                return;
            case 2:
                skbVar.a.J(1, true);
                return;
            default:
                skbVar.a.J(1, true);
                return;
        }
    }
}
