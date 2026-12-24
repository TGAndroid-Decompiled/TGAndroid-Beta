package defpackage;

import android.os.Bundle;
public final class ns4 implements Runnable {
    public final byte a;
    public final scc b;

    public ns4(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                if (sccVar.getParentLayout() != null) {
                    sccVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", sccVar.a);
                    zv1 zv1Var = new zv1(bundle);
                    zv1Var.Na = true;
                    sccVar.presentFragment(zv1Var);
                    return;
                }
                return;
            case 1:
                sccVar.z0();
                sccVar.D0();
                return;
            case 2:
                sccVar.z0();
                return;
            case 3:
                sccVar.T0(true);
                return;
            case 4:
                sccVar.B0 = null;
                sccVar.a1(true, false);
                return;
            case 5:
                sccVar.finishPreviewFragment();
                return;
            default:
                sccVar.O.postOnAnimation(new ns4(sccVar, (byte) 2));
                return;
        }
    }
}
