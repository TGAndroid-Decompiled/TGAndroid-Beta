package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class azc implements Runnable {
    public final byte a;
    public final nzc b;

    public azc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                if (nzcVar.J && (editTextBoldCursor = nzcVar.I) != null && editTextBoldCursor.isAttachedToWindow() && nzcVar.I.hasWindowFocus()) {
                    nzcVar.I.requestFocus();
                    if (gl.F3(nzcVar.I)) {
                        nzcVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = nzcVar.c0;
                if (f < 1.0f && nzcVar.b0 == null) {
                    tua tuaVar = new tua(new wm4(f));
                    nzcVar.b0 = tuaVar;
                    uua uuaVar = new uua(1.0f);
                    uuaVar.a(0.55f);
                    uuaVar.b(65.0f);
                    tuaVar.m = uuaVar;
                    nzcVar.b0.f(0.001f);
                    nzcVar.b0.b(new s10(nzcVar, (byte) 20));
                    nzcVar.b0.a(new tw0(nzcVar, (byte) 15));
                    nzcVar.b0.h();
                    return;
                }
                return;
            case 2:
                nzcVar.e0.setLoading(false);
                return;
            case 3:
                nzcVar.e0.setLoading(false);
                return;
            case 4:
                nzcVar.u0();
                return;
            case 5:
                nzcVar.presentFragment(ov1.fa(nzcVar.f.id));
                return;
            default:
                et2.u(null, 2131742844, p31.b0(nzcVar), 2131623994, 36);
                return;
        }
    }
}
