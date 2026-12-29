package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class uuf implements Runnable {
    public final byte a;
    public final gvf b;

    public uuf(gvf gvfVar, byte b) {
        this.a = b;
        this.b = gvfVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        gvf gvfVar = this.b;
        switch (b) {
            case 0:
                if (gvfVar.M && (editTextBoldCursor = gvfVar.L) != null && editTextBoldCursor.isAttachedToWindow() && gvfVar.L.hasWindowFocus()) {
                    gvfVar.L.requestFocus();
                    if (nm.J3(gvfVar.L)) {
                        gvfVar.M = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = gvfVar.f0;
                if (f < 1.0f && gvfVar.e0 == null) {
                    sza szaVar = new sza(new pp4(f));
                    gvfVar.e0 = szaVar;
                    tza tzaVar = new tza(1.0f);
                    tzaVar.a(0.55f);
                    tzaVar.b(65.0f);
                    szaVar.m = tzaVar;
                    gvfVar.e0.f(0.001f);
                    gvfVar.e0.b(new j30(gvfVar, (byte) 20));
                    gvfVar.e0.a(new yx0(gvfVar, (byte) 15));
                    gvfVar.e0.h();
                    return;
                }
                return;
            case 2:
                gvfVar.h0.setLoading(false);
                return;
            case 3:
                gvfVar.h0.setLoading(false);
                return;
            case 4:
                gvfVar.D0();
                return;
            case 5:
                gvfVar.presentFragment(yv1.ra(gvfVar.f.id));
                return;
            default:
                eu2.v(null, 2131742610, v41.b0(gvfVar), 2131623994, 36);
                return;
        }
    }
}
