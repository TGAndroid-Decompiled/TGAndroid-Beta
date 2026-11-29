package defpackage;

import android.os.Bundle;
public final class sp4 implements Runnable {
    public final byte a;
    public final u2c b;

    public sp4(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                if (u2cVar.getParentLayout() != null) {
                    u2cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", u2cVar.a);
                    zv1 zv1Var = new zv1(bundle);
                    zv1Var.Ha = true;
                    u2cVar.presentFragment(zv1Var);
                    return;
                }
                return;
            case 1:
                u2cVar.y0();
                u2cVar.C0();
                return;
            case 2:
                u2cVar.y0();
                return;
            case 3:
                u2cVar.S0(true);
                return;
            case 4:
                u2cVar.B0 = null;
                u2cVar.Z0(true, false);
                return;
            case 5:
                u2cVar.finishPreviewFragment();
                return;
            default:
                u2cVar.O.postOnAnimation(new sp4(u2cVar, (byte) 2));
                return;
        }
    }
}
