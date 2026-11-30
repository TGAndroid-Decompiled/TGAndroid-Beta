package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class lwc implements Runnable {
    public final byte a;
    public final zwc b;

    public lwc(zwc zwcVar, byte b) {
        this.a = b;
        this.b = zwcVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        zwc zwcVar = this.b;
        switch (b) {
            case 0:
                if (zwcVar.J && (editTextBoldCursor = zwcVar.I) != null && editTextBoldCursor.isAttachedToWindow() && zwcVar.I.hasWindowFocus()) {
                    zwcVar.I.requestFocus();
                    if (gl.F3(zwcVar.I)) {
                        zwcVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = zwcVar.c0;
                if (f < 1.0f && zwcVar.b0 == null) {
                    hsa hsaVar = new hsa(new tl4(f));
                    zwcVar.b0 = hsaVar;
                    isa isaVar = new isa(1.0f);
                    isaVar.a(0.55f);
                    isaVar.b(65.0f);
                    hsaVar.m = isaVar;
                    zwcVar.b0.f(0.001f);
                    zwcVar.b0.b(new h10(zwcVar, (byte) 21));
                    zwcVar.b0.a(new iw0(zwcVar, (byte) 14));
                    zwcVar.b0.h();
                    return;
                }
                return;
            case 2:
                zwcVar.e0.setLoading(false);
                return;
            case 3:
                zwcVar.e0.setLoading(false);
                return;
            case 4:
                zwcVar.t0();
                return;
            case 5:
                zwcVar.presentFragment(cv1.ga(zwcVar.f.id));
                return;
            default:
                ks2.v(null, 2131742844, e31.b0(zwcVar), 2131623994, 36);
                return;
        }
    }
}
