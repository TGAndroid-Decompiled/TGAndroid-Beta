package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class j4d implements Runnable {
    public final byte a;
    public final v4d b;

    public j4d(v4d v4dVar, byte b) {
        this.a = b;
        this.b = v4dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        v4d v4dVar = this.b;
        switch (b) {
            case 0:
                if (v4dVar.J && (editTextBoldCursor = v4dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && v4dVar.I.hasWindowFocus()) {
                    v4dVar.I.requestFocus();
                    if (bm.H3(v4dVar.I)) {
                        v4dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = v4dVar.c0;
                if (f < 1.0f && v4dVar.b0 == null) {
                    nza nzaVar = new nza(new vo4(f));
                    v4dVar.b0 = nzaVar;
                    oza ozaVar = new oza(1.0f);
                    ozaVar.a(0.55f);
                    ozaVar.b(65.0f);
                    nzaVar.m = ozaVar;
                    v4dVar.b0.f(0.001f);
                    v4dVar.b0.b(new p20(v4dVar, (byte) 20));
                    v4dVar.b0.a(new qx0(v4dVar, (byte) 15));
                    v4dVar.b0.h();
                    return;
                }
                return;
            case 2:
                v4dVar.e0.setLoading(false);
                return;
            case 3:
                v4dVar.e0.setLoading(false);
                return;
            case 4:
                v4dVar.w0();
                return;
            case 5:
                v4dVar.presentFragment(gw1.da(v4dVar.f.id));
                return;
            default:
                zu2.u(null, 2131742754, m41.b0(v4dVar), 2131623994, 36);
                return;
        }
    }
}
