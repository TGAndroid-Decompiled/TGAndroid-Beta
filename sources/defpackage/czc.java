package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class czc implements Runnable {
    public final byte a;
    public final pzc b;

    public czc(pzc pzcVar, byte b) {
        this.a = b;
        this.b = pzcVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        pzc pzcVar = this.b;
        switch (b) {
            case 0:
                if (pzcVar.J && (editTextBoldCursor = pzcVar.I) != null && editTextBoldCursor.isAttachedToWindow() && pzcVar.I.hasWindowFocus()) {
                    pzcVar.I.requestFocus();
                    if (gl.F3(pzcVar.I)) {
                        pzcVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = pzcVar.c0;
                if (f < 1.0f && pzcVar.b0 == null) {
                    uua uuaVar = new uua(new vm4(f));
                    pzcVar.b0 = uuaVar;
                    vua vuaVar = new vua(1.0f);
                    vuaVar.a(0.55f);
                    vuaVar.b(65.0f);
                    uuaVar.m = vuaVar;
                    pzcVar.b0.f(0.001f);
                    pzcVar.b0.b(new s10(pzcVar, (byte) 20));
                    pzcVar.b0.a(new tw0(pzcVar, (byte) 15));
                    pzcVar.b0.h();
                    return;
                }
                return;
            case 2:
                pzcVar.e0.setLoading(false);
                return;
            case 3:
                pzcVar.e0.setLoading(false);
                return;
            case 4:
                pzcVar.v0();
                return;
            case 5:
                pzcVar.presentFragment(ov1.ga(pzcVar.f.id));
                return;
            default:
                et2.u(null, 2131742842, p31.b0(pzcVar), 2131623994, 36);
                return;
        }
    }
}
