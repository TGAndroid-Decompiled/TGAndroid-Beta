package defpackage;

import org.telegram.ui.Components.s;
public final class bt9 implements Runnable {
    public final byte a;
    public final lh3 b;

    public bt9(lh3 lh3Var, byte b) {
        this.a = b;
        this.b = lh3Var;
    }

    @Override
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) lh3Var.b;
                sVar.v0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                qe4.b(sb.toString());
                sVar.B();
                return;
            default:
                s sVar2 = (s) lh3Var.b;
                sVar2.w();
                sVar2.x(true);
                return;
        }
    }
}
