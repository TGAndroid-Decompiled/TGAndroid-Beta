package defpackage;

import android.os.Bundle;
public final class nx4 implements Runnable {
    public final byte a;
    public final qkc b;

    public nx4(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                if (qkcVar.getParentLayout() != null) {
                    qkcVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", qkcVar.a);
                    yx1 yx1Var = new yx1(bundle);
                    yx1Var.Ra = true;
                    qkcVar.presentFragment(yx1Var);
                    return;
                }
                return;
            case 1:
                qkcVar.G0();
                qkcVar.K0();
                return;
            case 2:
                qkcVar.G0();
                return;
            case 3:
                qkcVar.a1(true);
                return;
            case 4:
                qkcVar.E0 = null;
                qkcVar.h1(true, false);
                return;
            case 5:
                qkcVar.finishPreviewFragment();
                return;
            default:
                qkcVar.R.postOnAnimation(new nx4(qkcVar, (byte) 2));
                return;
        }
    }
}
