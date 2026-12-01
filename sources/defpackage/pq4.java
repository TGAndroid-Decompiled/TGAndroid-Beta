package defpackage;

import android.os.Bundle;
public final class pq4 implements Runnable {
    public final byte a;
    public final w4c b;

    public pq4(w4c w4cVar, byte b) {
        this.a = b;
        this.b = w4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                if (w4cVar.getParentLayout() != null) {
                    w4cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", w4cVar.a);
                    ov1 ov1Var = new ov1(bundle);
                    ov1Var.Ia = true;
                    w4cVar.presentFragment(ov1Var);
                    return;
                }
                return;
            case 1:
                w4cVar.x0();
                w4cVar.B0();
                return;
            case 2:
                w4cVar.x0();
                return;
            case 3:
                w4cVar.R0(true);
                return;
            case 4:
                w4cVar.B0 = null;
                w4cVar.Y0(true, false);
                return;
            case 5:
                w4cVar.finishPreviewFragment();
                return;
            default:
                w4cVar.O.postOnAnimation(new pq4(w4cVar, (byte) 2));
                return;
        }
    }
}
