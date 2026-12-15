package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class h4d implements Runnable {
    public final byte a;
    public final t4d b;

    public h4d(t4d t4dVar, byte b) {
        this.a = b;
        this.b = t4dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        t4d t4dVar = this.b;
        switch (b) {
            case 0:
                if (t4dVar.J && (editTextBoldCursor = t4dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && t4dVar.I.hasWindowFocus()) {
                    t4dVar.I.requestFocus();
                    if (bm.H3(t4dVar.I)) {
                        t4dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = t4dVar.c0;
                if (f < 1.0f && t4dVar.b0 == null) {
                    mza mzaVar = new mza(new uo4(f));
                    t4dVar.b0 = mzaVar;
                    nza nzaVar = new nza(1.0f);
                    nzaVar.a(0.55f);
                    nzaVar.b(65.0f);
                    mzaVar.m = nzaVar;
                    t4dVar.b0.f(0.001f);
                    t4dVar.b0.b(new p20(t4dVar, (byte) 20));
                    t4dVar.b0.a(new qx0(t4dVar, (byte) 15));
                    t4dVar.b0.h();
                    return;
                }
                return;
            case 2:
                t4dVar.e0.setLoading(false);
                return;
            case 3:
                t4dVar.e0.setLoading(false);
                return;
            case 4:
                t4dVar.w0();
                return;
            case 5:
                t4dVar.presentFragment(gw1.da(t4dVar.f.id));
                return;
            default:
                zu2.u(null, 2131742754, m41.b0(t4dVar), 2131623994, 36);
                return;
        }
    }
}
