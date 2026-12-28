package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class brf implements Runnable {
    public final byte a;
    public final nrf b;

    public brf(nrf nrfVar, byte b) {
        this.a = b;
        this.b = nrfVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        nrf nrfVar = this.b;
        switch (b) {
            case 0:
                if (nrfVar.M && (editTextBoldCursor = nrfVar.L) != null && editTextBoldCursor.isAttachedToWindow() && nrfVar.L.hasWindowFocus()) {
                    nrfVar.L.requestFocus();
                    if (nm.J3(nrfVar.L)) {
                        nrfVar.M = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = nrfVar.f0;
                if (f < 1.0f && nrfVar.e0 == null) {
                    xxa xxaVar = new xxa(new op4(f));
                    nrfVar.e0 = xxaVar;
                    yxa yxaVar = new yxa(1.0f);
                    yxaVar.a(0.55f);
                    yxaVar.b(65.0f);
                    xxaVar.m = yxaVar;
                    nrfVar.e0.f(0.001f);
                    nrfVar.e0.b(new j30(nrfVar, (byte) 20));
                    nrfVar.e0.a(new yx0(nrfVar, (byte) 15));
                    nrfVar.e0.h();
                    return;
                }
                return;
            case 2:
                nrfVar.h0.setLoading(false);
                return;
            case 3:
                nrfVar.h0.setLoading(false);
                return;
            case 4:
                nrfVar.D0();
                return;
            case 5:
                nrfVar.presentFragment(yv1.ra(nrfVar.f.id));
                return;
            default:
                du2.v(null, 2131742645, u41.b0(nrfVar), 2131623994, 36);
                return;
        }
    }
}
