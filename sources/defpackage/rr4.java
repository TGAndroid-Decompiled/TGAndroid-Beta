package defpackage;

import android.os.Bundle;
public final class rr4 implements Runnable {
    public final byte a;
    public final f7c b;

    public rr4(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                if (f7cVar.getParentLayout() != null) {
                    f7cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", f7cVar.a);
                    bw1 bw1Var = new bw1(bundle);
                    bw1Var.Ia = true;
                    f7cVar.presentFragment(bw1Var);
                    return;
                }
                return;
            case 1:
                f7cVar.y0();
                f7cVar.C0();
                return;
            case 2:
                f7cVar.y0();
                return;
            case 3:
                f7cVar.S0(true);
                return;
            case 4:
                f7cVar.B0 = null;
                f7cVar.Z0(true, false);
                return;
            case 5:
                f7cVar.finishPreviewFragment();
                return;
            default:
                f7cVar.O.postOnAnimation(new rr4(f7cVar, (byte) 2));
                return;
        }
    }
}
