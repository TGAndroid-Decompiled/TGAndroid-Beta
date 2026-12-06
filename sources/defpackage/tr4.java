package defpackage;

import android.os.Bundle;
public final class tr4 implements Runnable {
    public final byte a;
    public final l7c b;

    public tr4(l7c l7cVar, byte b) {
        this.a = b;
        this.b = l7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l7c l7cVar = this.b;
        switch (b) {
            case 0:
                if (l7cVar.getParentLayout() != null) {
                    l7cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", l7cVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.Ia = true;
                    l7cVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 1:
                l7cVar.y0();
                l7cVar.C0();
                return;
            case 2:
                l7cVar.y0();
                return;
            case 3:
                l7cVar.S0(true);
                return;
            case 4:
                l7cVar.B0 = null;
                l7cVar.Z0(true, false);
                return;
            case 5:
                l7cVar.finishPreviewFragment();
                return;
            default:
                l7cVar.O.postOnAnimation(new tr4(l7cVar, (byte) 2));
                return;
        }
    }
}
