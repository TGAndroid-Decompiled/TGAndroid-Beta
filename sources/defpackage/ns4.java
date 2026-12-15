package defpackage;

import android.os.Bundle;
public final class ns4 implements Runnable {
    public final byte a;
    public final bac b;

    public ns4(bac bacVar, byte b) {
        this.a = b;
        this.b = bacVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bac bacVar = this.b;
        switch (b) {
            case 0:
                if (bacVar.getParentLayout() != null) {
                    bacVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", bacVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.La = true;
                    bacVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 1:
                bacVar.z0();
                bacVar.D0();
                return;
            case 2:
                bacVar.z0();
                return;
            case 3:
                bacVar.T0(true);
                return;
            case 4:
                bacVar.B0 = null;
                bacVar.a1(true, false);
                return;
            case 5:
                bacVar.finishPreviewFragment();
                return;
            default:
                bacVar.O.postOnAnimation(new ns4(bacVar, (byte) 2));
                return;
        }
    }
}
