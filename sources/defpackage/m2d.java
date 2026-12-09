package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class m2d implements Runnable {
    public final byte a;
    public final a3d b;

    public m2d(a3d a3dVar, byte b) {
        this.a = b;
        this.b = a3dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        a3d a3dVar = this.b;
        switch (b) {
            case 0:
                if (a3dVar.J && (editTextBoldCursor = a3dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && a3dVar.I.hasWindowFocus()) {
                    a3dVar.I.requestFocus();
                    if (bm.H3(a3dVar.I)) {
                        a3dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = a3dVar.c0;
                if (f < 1.0f && a3dVar.b0 == null) {
                    fya fyaVar = new fya(new fo4(f));
                    a3dVar.b0 = fyaVar;
                    gya gyaVar = new gya(1.0f);
                    gyaVar.a(0.55f);
                    gyaVar.b(65.0f);
                    fyaVar.m = gyaVar;
                    a3dVar.b0.f(0.001f);
                    a3dVar.b0.b(new q20(a3dVar, (byte) 20));
                    a3dVar.b0.a(new qx0(a3dVar, (byte) 15));
                    a3dVar.b0.h();
                    return;
                }
                return;
            case 2:
                a3dVar.e0.setLoading(false);
                return;
            case 3:
                a3dVar.e0.setLoading(false);
                return;
            case 4:
                a3dVar.v0();
                return;
            case 5:
                a3dVar.presentFragment(kw1.ga(a3dVar.f.id));
                return;
            default:
                lu2.u(null, 2131742785, m41.b0(a3dVar), 2131623994, 36);
                return;
        }
    }
}
