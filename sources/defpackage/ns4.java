package defpackage;

import android.os.Bundle;
public final class ns4 implements Runnable {
    public final byte a;
    public final dac b;

    public ns4(dac dacVar, byte b) {
        this.a = b;
        this.b = dacVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                if (dacVar.getParentLayout() != null) {
                    dacVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", dacVar.a);
                    gw1 gw1Var = new gw1(bundle);
                    gw1Var.La = true;
                    dacVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 1:
                dacVar.z0();
                dacVar.D0();
                return;
            case 2:
                dacVar.z0();
                return;
            case 3:
                dacVar.T0(true);
                return;
            case 4:
                dacVar.B0 = null;
                dacVar.a1(true, false);
                return;
            case 5:
                dacVar.finishPreviewFragment();
                return;
            default:
                dacVar.O.postOnAnimation(new ns4(dacVar, (byte) 2));
                return;
        }
    }
}
