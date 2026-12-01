package defpackage;

import android.os.Bundle;
public final class oq4 implements Runnable {
    public final byte a;
    public final t4c b;

    public oq4(t4c t4cVar, byte b) {
        this.a = b;
        this.b = t4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t4c t4cVar = this.b;
        switch (b) {
            case 0:
                if (t4cVar.getParentLayout() != null) {
                    t4cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", t4cVar.a);
                    ov1 ov1Var = new ov1(bundle);
                    ov1Var.Ia = true;
                    t4cVar.presentFragment(ov1Var);
                    return;
                }
                return;
            case 1:
                t4cVar.x0();
                t4cVar.B0();
                return;
            case 2:
                t4cVar.x0();
                return;
            case 3:
                t4cVar.R0(true);
                return;
            case 4:
                t4cVar.B0 = null;
                t4cVar.Y0(true, false);
                return;
            case 5:
                t4cVar.finishPreviewFragment();
                return;
            default:
                t4cVar.O.postOnAnimation(new oq4(t4cVar, (byte) 2));
                return;
        }
    }
}
