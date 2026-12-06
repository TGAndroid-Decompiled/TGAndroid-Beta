package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class s1d implements Runnable {
    public final byte a;
    public final e2d b;

    public s1d(e2d e2dVar, byte b) {
        this.a = b;
        this.b = e2dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        e2d e2dVar = this.b;
        switch (b) {
            case 0:
                if (e2dVar.J && (editTextBoldCursor = e2dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && e2dVar.I.hasWindowFocus()) {
                    e2dVar.I.requestFocus();
                    if (ul.G3(e2dVar.I)) {
                        e2dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = e2dVar.c0;
                if (f < 1.0f && e2dVar.b0 == null) {
                    jxa jxaVar = new jxa(new ao4(f));
                    e2dVar.b0 = jxaVar;
                    kxa kxaVar = new kxa(1.0f);
                    kxaVar.a(0.55f);
                    kxaVar.b(65.0f);
                    jxaVar.m = kxaVar;
                    e2dVar.b0.f(0.001f);
                    e2dVar.b0.b(new l20(e2dVar, (byte) 20));
                    e2dVar.b0.a(new lx0(e2dVar, (byte) 15));
                    e2dVar.b0.h();
                    return;
                }
                return;
            case 2:
                e2dVar.e0.setLoading(false);
                return;
            case 3:
                e2dVar.e0.setLoading(false);
                return;
            case 4:
                e2dVar.v0();
                return;
            case 5:
                e2dVar.presentFragment(gw1.ga(e2dVar.f.id));
                return;
            default:
                gu2.u(null, 2131742794, h41.b0(e2dVar), 2131623994, 36);
                return;
        }
    }
}
