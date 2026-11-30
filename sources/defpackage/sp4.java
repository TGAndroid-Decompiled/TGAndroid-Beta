package defpackage;

import android.os.Bundle;
public final class sp4 implements Runnable {
    public final byte a;
    public final r3c b;

    public sp4(r3c r3cVar, byte b) {
        this.a = b;
        this.b = r3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r3c r3cVar = this.b;
        switch (b) {
            case 0:
                if (r3cVar.getParentLayout() != null) {
                    r3cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", r3cVar.a);
                    cv1 cv1Var = new cv1(bundle);
                    cv1Var.Ia = true;
                    r3cVar.presentFragment(cv1Var);
                    return;
                }
                return;
            case 1:
                r3cVar.x0();
                r3cVar.B0();
                return;
            case 2:
                r3cVar.x0();
                return;
            case 3:
                r3cVar.R0(true);
                return;
            case 4:
                r3cVar.B0 = null;
                r3cVar.Y0(true, false);
                return;
            case 5:
                r3cVar.finishPreviewFragment();
                return;
            default:
                r3cVar.O.postOnAnimation(new sp4(r3cVar, (byte) 2));
                return;
        }
    }
}
