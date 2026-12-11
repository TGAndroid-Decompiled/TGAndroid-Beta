package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class c2d implements Runnable {
    public final byte a;
    public final p2d b;

    public c2d(p2d p2dVar, byte b) {
        this.a = b;
        this.b = p2dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        p2d p2dVar = this.b;
        switch (b) {
            case 0:
                if (p2dVar.J && (editTextBoldCursor = p2dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && p2dVar.I.hasWindowFocus()) {
                    p2dVar.I.requestFocus();
                    if (am.H3(p2dVar.I)) {
                        p2dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = p2dVar.c0;
                if (f < 1.0f && p2dVar.b0 == null) {
                    zxa zxaVar = new zxa(new eo4(f));
                    p2dVar.b0 = zxaVar;
                    aya ayaVar = new aya(1.0f);
                    ayaVar.a(0.55f);
                    ayaVar.b(65.0f);
                    zxaVar.m = ayaVar;
                    p2dVar.b0.f(0.001f);
                    p2dVar.b0.b(new p20(p2dVar, (byte) 20));
                    p2dVar.b0.a(new qx0(p2dVar, (byte) 15));
                    p2dVar.b0.h();
                    return;
                }
                return;
            case 2:
                p2dVar.e0.setLoading(false);
                return;
            case 3:
                p2dVar.e0.setLoading(false);
                return;
            case 4:
                p2dVar.w0();
                return;
            case 5:
                p2dVar.presentFragment(hw1.ha(p2dVar.f.id));
                return;
            default:
                ku2.u(null, 2131742771, m41.b0(p2dVar), 2131623994, 36);
                return;
        }
    }
}
