package defpackage;

import android.os.Bundle;
public final class oq4 implements Runnable {
    public final byte a;
    public final y4c b;

    public oq4(y4c y4cVar, byte b) {
        this.a = b;
        this.b = y4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y4c y4cVar = this.b;
        switch (b) {
            case 0:
                if (y4cVar.getParentLayout() != null) {
                    y4cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", y4cVar.a);
                    ov1 ov1Var = new ov1(bundle);
                    ov1Var.Ia = true;
                    y4cVar.presentFragment(ov1Var);
                    return;
                }
                return;
            case 1:
                y4cVar.y0();
                y4cVar.C0();
                return;
            case 2:
                y4cVar.y0();
                return;
            case 3:
                y4cVar.S0(true);
                return;
            case 4:
                y4cVar.B0 = null;
                y4cVar.Z0(true, false);
                return;
            case 5:
                y4cVar.finishPreviewFragment();
                return;
            default:
                y4cVar.O.postOnAnimation(new oq4(y4cVar, (byte) 2));
                return;
        }
    }
}
