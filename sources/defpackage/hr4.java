package defpackage;

import android.os.Bundle;
public final class hr4 implements Runnable {
    public final byte a;
    public final q5c b;

    public hr4(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                if (q5cVar.getParentLayout() != null) {
                    q5cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", q5cVar.a);
                    bw1 bw1Var = new bw1(bundle);
                    bw1Var.Ia = true;
                    q5cVar.presentFragment(bw1Var);
                    return;
                }
                return;
            case 1:
                q5cVar.y0();
                q5cVar.C0();
                return;
            case 2:
                q5cVar.y0();
                return;
            case 3:
                q5cVar.S0(true);
                return;
            case 4:
                q5cVar.B0 = null;
                q5cVar.Z0(true, false);
                return;
            case 5:
                q5cVar.finishPreviewFragment();
                return;
            default:
                q5cVar.O.postOnAnimation(new hr4(q5cVar, (byte) 2));
                return;
        }
    }
}
