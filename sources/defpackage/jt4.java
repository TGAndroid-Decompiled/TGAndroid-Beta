package defpackage;

import android.os.Bundle;
public final class jt4 implements Runnable {
    public final byte a;
    public final xxe b;

    public jt4(xxe xxeVar, byte b) {
        this.a = b;
        this.b = xxeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xxe xxeVar = this.b;
        switch (b) {
            case 0:
                if (xxeVar.getParentLayout() != null) {
                    xxeVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", xxeVar.a);
                    yv1 yv1Var = new yv1(bundle);
                    yv1Var.Sa = true;
                    xxeVar.presentFragment(yv1Var);
                    return;
                }
                return;
            case 1:
                xxeVar.G0();
                xxeVar.K0();
                return;
            case 2:
                xxeVar.G0();
                return;
            case 3:
                xxeVar.a1(true);
                return;
            case 4:
                xxeVar.E0 = null;
                xxeVar.h1(true, false);
                return;
            case 5:
                xxeVar.finishPreviewFragment();
                return;
            default:
                xxeVar.R.postOnAnimation(new jt4(xxeVar, (byte) 2));
                return;
        }
    }
}
