package defpackage;

import android.os.Bundle;
public final class hx4 implements Runnable {
    public final byte a;
    public final u3e b;

    public hx4(u3e u3eVar, byte b) {
        this.a = b;
        this.b = u3eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u3e u3eVar = this.b;
        switch (b) {
            case 0:
                if (u3eVar.getParentLayout() != null) {
                    u3eVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", u3eVar.a);
                    rx1 rx1Var = new rx1(bundle);
                    rx1Var.Sa = true;
                    u3eVar.presentFragment(rx1Var);
                    return;
                }
                return;
            case 1:
                u3eVar.G0();
                u3eVar.K0();
                return;
            case 2:
                u3eVar.G0();
                return;
            case 3:
                u3eVar.a1(true);
                return;
            case 4:
                u3eVar.E0 = null;
                u3eVar.h1(true, false);
                return;
            case 5:
                u3eVar.finishPreviewFragment();
                return;
            default:
                u3eVar.R.postOnAnimation(new hx4(u3eVar, (byte) 2));
                return;
        }
    }
}
