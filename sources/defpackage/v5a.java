package defpackage;

import org.telegram.ui.Components.s;
public final class v5a implements Runnable {
    public final byte a;
    public final mo4 b;

    public v5a(mo4 mo4Var, byte b) {
        this.a = b;
        this.b = mo4Var;
    }

    @Override
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        mo4 mo4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) mo4Var.b;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                rk4.b(sb.toString());
                sVar.B();
                return;
            default:
                s sVar2 = (s) mo4Var.b;
                sVar2.w();
                sVar2.x(true);
                return;
        }
    }
}
