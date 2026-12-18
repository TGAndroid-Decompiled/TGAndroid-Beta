package defpackage;

import android.os.Bundle;
public final class jw4 implements Runnable {
    public final byte a;
    public final lic b;

    public jw4(lic licVar, byte b) {
        this.a = b;
        this.b = licVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lic licVar = this.b;
        switch (b) {
            case 0:
                if (licVar.getParentLayout() != null) {
                    licVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", licVar.a);
                    zw1 zw1Var = new zw1(bundle);
                    zw1Var.Pa = true;
                    licVar.presentFragment(zw1Var);
                    return;
                }
                return;
            case 1:
                licVar.G0();
                licVar.K0();
                return;
            case 2:
                licVar.G0();
                return;
            case 3:
                licVar.a1(true);
                return;
            case 4:
                licVar.E0 = null;
                licVar.h1(true, false);
                return;
            case 5:
                licVar.finishPreviewFragment();
                return;
            default:
                licVar.R.postOnAnimation(new jw4(licVar, (byte) 2));
                return;
        }
    }
}
