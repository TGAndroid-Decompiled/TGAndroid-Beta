package defpackage;

import android.os.Bundle;
public final class ir4 implements Runnable {
    public final byte a;
    public final r5c b;

    public ir4(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                if (r5cVar.getParentLayout() != null) {
                    r5cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", r5cVar.a);
                    bw1 bw1Var = new bw1(bundle);
                    bw1Var.Ia = true;
                    r5cVar.presentFragment(bw1Var);
                    return;
                }
                return;
            case 1:
                r5cVar.y0();
                r5cVar.C0();
                return;
            case 2:
                r5cVar.y0();
                return;
            case 3:
                r5cVar.S0(true);
                return;
            case 4:
                r5cVar.B0 = null;
                r5cVar.Z0(true, false);
                return;
            case 5:
                r5cVar.finishPreviewFragment();
                return;
            default:
                r5cVar.O.postOnAnimation(new ir4(r5cVar, (byte) 2));
                return;
        }
    }
}
