package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class qv1 extends f31 {
    public final byte d = 1;
    public final View e;
    public final Object f;

    public qv1(tv1 tv1Var, zn1 zn1Var) {
        this.f = tv1Var;
        this.e = zn1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    an.i3(new xk1(this, (zn1) view, (byte) 22), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    an.i3(new c57((pj6) view, (byte) 27), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        View view = this.e;
        switch (b) {
            case 0:
                zv1 zv1Var = ((tv1) obj).a;
                zn1 zn1Var = (zn1) view;
                zv1Var.U.Gc = zn1Var.getMessageObject().i1();
                rx1 rx1Var = zv1Var.U;
                rx1Var.Hc = 4;
                rx1Var.Ic = null;
                zn1Var.getMessageObject().r = true;
                zn1Var.invalidate();
                return;
            default:
                ((pj6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public qv1(pj6 pj6Var, CharacterStyle characterStyle) {
        this.e = pj6Var;
        this.f = characterStyle;
    }
}
