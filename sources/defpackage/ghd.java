package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class ghd implements Runnable {
    public final byte a;
    public final thd b;

    public ghd(thd thdVar, byte b) {
        this.a = b;
        this.b = thdVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        thd thdVar = this.b;
        switch (b) {
            case 0:
                if (thdVar.M && (editTextBoldCursor = thdVar.L) != null && editTextBoldCursor.isAttachedToWindow() && thdVar.L.hasWindowFocus()) {
                    thdVar.L.requestFocus();
                    if (cn.I3(thdVar.L)) {
                        thdVar.M = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = thdVar.f0;
                if (f < 1.0f && thdVar.e0 == null) {
                    g9b g9bVar = new g9b(new tt4(f));
                    thdVar.e0 = g9bVar;
                    h9b h9bVar = new h9b(1.0f);
                    h9bVar.a(0.55f);
                    h9bVar.b(65.0f);
                    g9bVar.m = h9bVar;
                    thdVar.e0.f(0.001f);
                    thdVar.e0.b(new a40(thdVar, (byte) 20));
                    thdVar.e0.a(new dz0(thdVar, (byte) 15));
                    thdVar.e0.h();
                    return;
                }
                return;
            case 2:
                thdVar.h0.setLoading(false);
                return;
            case 3:
                thdVar.h0.setLoading(false);
                return;
            case 4:
                thdVar.D0();
                return;
            case 5:
                thdVar.presentFragment(yx1.na(thdVar.f.id));
                return;
            default:
                ax2.v(null, 2131742642, d61.b0(thdVar), 2131623994, 36);
                return;
        }
    }
}
