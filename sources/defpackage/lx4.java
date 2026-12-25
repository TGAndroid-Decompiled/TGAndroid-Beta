package defpackage;

import android.os.Bundle;
public final class lx4 implements Runnable {
    public final byte a;
    public final gjc b;

    public lx4(gjc gjcVar, byte b) {
        this.a = b;
        this.b = gjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gjc gjcVar = this.b;
        switch (b) {
            case 0:
                if (gjcVar.getParentLayout() != null) {
                    gjcVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", gjcVar.a);
                    wx1 wx1Var = new wx1(bundle);
                    wx1Var.Ra = true;
                    gjcVar.presentFragment(wx1Var);
                    return;
                }
                return;
            case 1:
                gjcVar.G0();
                gjcVar.K0();
                return;
            case 2:
                gjcVar.G0();
                return;
            case 3:
                gjcVar.a1(true);
                return;
            case 4:
                gjcVar.E0 = null;
                gjcVar.h1(true, false);
                return;
            case 5:
                gjcVar.finishPreviewFragment();
                return;
            default:
                gjcVar.R.postOnAnimation(new lx4(gjcVar, (byte) 2));
                return;
        }
    }
}
