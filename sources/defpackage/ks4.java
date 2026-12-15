package defpackage;

import android.os.Bundle;
public final class ks4 implements Runnable {
    public final byte a;
    public final s9c b;

    public ks4(s9c s9cVar, byte b) {
        this.a = b;
        this.b = s9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s9c s9cVar = this.b;
        switch (b) {
            case 0:
                if (s9cVar.getParentLayout() != null) {
                    s9cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", s9cVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.La = true;
                    s9cVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 1:
                s9cVar.z0();
                s9cVar.D0();
                return;
            case 2:
                s9cVar.z0();
                return;
            case 3:
                s9cVar.T0(true);
                return;
            case 4:
                s9cVar.B0 = null;
                s9cVar.a1(true, false);
                return;
            case 5:
                s9cVar.finishPreviewFragment();
                return;
            default:
                s9cVar.O.postOnAnimation(new ks4(s9cVar, (byte) 2));
                return;
        }
    }
}
