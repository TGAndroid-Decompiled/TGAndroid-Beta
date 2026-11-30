package defpackage;

import android.os.Bundle;
public final class np4 implements Runnable {
    public final byte a;
    public final k2c b;

    public np4(k2c k2cVar, byte b) {
        this.a = b;
        this.b = k2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k2c k2cVar = this.b;
        switch (b) {
            case 0:
                if (k2cVar.getParentLayout() != null) {
                    k2cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", k2cVar.a);
                    cv1 cv1Var = new cv1(bundle);
                    cv1Var.Ha = true;
                    k2cVar.presentFragment(cv1Var);
                    return;
                }
                return;
            case 1:
                k2cVar.x0();
                k2cVar.B0();
                return;
            case 2:
                k2cVar.x0();
                return;
            case 3:
                k2cVar.R0(true);
                return;
            case 4:
                k2cVar.B0 = null;
                k2cVar.Y0(true, false);
                return;
            case 5:
                k2cVar.finishPreviewFragment();
                return;
            default:
                k2cVar.O.postOnAnimation(new np4(k2cVar, (byte) 2));
                return;
        }
    }
}
