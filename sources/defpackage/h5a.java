package defpackage;

import org.telegram.ui.Components.s;
public final class h5a implements Runnable {
    public final byte a;
    public final kn4 b;

    public h5a(kn4 kn4Var, byte b) {
        this.a = b;
        this.b = kn4Var;
    }

    @Override
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        kn4 kn4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) kn4Var.a;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                pj4.b(sb.toString());
                sVar.A();
                return;
            default:
                s sVar2 = (s) kn4Var.a;
                sVar2.w();
                sVar2.x(true);
                return;
        }
    }
}
