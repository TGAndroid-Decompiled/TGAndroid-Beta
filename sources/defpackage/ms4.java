package defpackage;

import android.os.Bundle;
public final class ms4 implements Runnable {
    public final byte a;
    public final z9c b;

    public ms4(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z9c z9cVar = this.b;
        switch (b) {
            case 0:
                if (z9cVar.getParentLayout() != null) {
                    z9cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", z9cVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.La = true;
                    z9cVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 1:
                z9cVar.z0();
                z9cVar.D0();
                return;
            case 2:
                z9cVar.z0();
                return;
            case 3:
                z9cVar.T0(true);
                return;
            case 4:
                z9cVar.B0 = null;
                z9cVar.a1(true, false);
                return;
            case 5:
                z9cVar.finishPreviewFragment();
                return;
            default:
                z9cVar.O.postOnAnimation(new ms4(z9cVar, (byte) 2));
                return;
        }
    }
}
