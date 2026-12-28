package defpackage;

import org.telegram.ui.Components.s;
public final class fx9 implements Runnable {
    public final byte a;
    public final mk4 b;

    public fx9(mk4 mk4Var, byte b) {
        this.a = b;
        this.b = mk4Var;
    }

    @Override
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        mk4 mk4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) mk4Var.a;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                tg4.b(sb.toString());
                sVar.B();
                return;
            default:
                s sVar2 = (s) mk4Var.a;
                sVar2.w();
                sVar2.x(true);
                return;
        }
    }
}
