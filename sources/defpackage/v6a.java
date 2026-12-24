package defpackage;

import org.telegram.ui.Components.s;
public final class v6a implements Runnable {
    public final byte a;
    public final oo4 b;

    public v6a(oo4 oo4Var, byte b) {
        this.a = b;
        this.b = oo4Var;
    }

    @Override
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        oo4 oo4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) oo4Var.b;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                tk4.b(sb.toString());
                sVar.A();
                return;
            default:
                s sVar2 = (s) oo4Var.b;
                sVar2.w();
                sVar2.x(true);
                return;
        }
    }
}
