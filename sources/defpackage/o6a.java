package defpackage;

import org.telegram.ui.Components.s;
public final class o6a implements Runnable {
    public final byte a;
    public final hk3 b;

    public o6a(hk3 hk3Var, byte b) {
        this.a = b;
        this.b = hk3Var;
    }

    @Override
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        hk3 hk3Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) hk3Var.b;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                mk4.b(sb.toString());
                sVar.B();
                return;
            default:
                s sVar2 = (s) hk3Var.b;
                sVar2.w();
                sVar2.x(true);
                return;
        }
    }
}
