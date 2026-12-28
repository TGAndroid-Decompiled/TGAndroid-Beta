package defpackage;

import android.os.Bundle;
public final class it4 implements Runnable {
    public final byte a;
    public final uue b;

    public it4(uue uueVar, byte b) {
        this.a = b;
        this.b = uueVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uue uueVar = this.b;
        switch (b) {
            case 0:
                if (uueVar.getParentLayout() != null) {
                    uueVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", uueVar.a);
                    yv1 yv1Var = new yv1(bundle);
                    yv1Var.Sa = true;
                    uueVar.presentFragment(yv1Var);
                    return;
                }
                return;
            case 1:
                uueVar.G0();
                uueVar.K0();
                return;
            case 2:
                uueVar.G0();
                return;
            case 3:
                uueVar.a1(true);
                return;
            case 4:
                uueVar.E0 = null;
                uueVar.h1(true, false);
                return;
            case 5:
                uueVar.finishPreviewFragment();
                return;
            default:
                uueVar.R.postOnAnimation(new it4(uueVar, (byte) 2));
                return;
        }
    }
}
