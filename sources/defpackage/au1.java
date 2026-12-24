package defpackage;

import android.text.style.CharacterStyle;
import android.view.View;
public final class au1 extends r11 {
    public final byte d = 0;
    public final View e;
    public final Object f;

    public au1(du1 du1Var, im1 im1Var) {
        this.f = du1Var;
        this.e = im1Var;
    }

    @Override
    public final void c(boolean z) {
        byte b = this.d;
        View view = this.e;
        switch (b) {
            case 0:
                if (!z) {
                    bm.h3(new ek1(this, (im1) view, (byte) 20), 250L);
                    return;
                }
                return;
            default:
                if (!z) {
                    bm.h3(new hb7((ud6) view, (byte) 19), 240L);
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
                iu1 iu1Var = ((du1) obj).a;
                im1 im1Var = (im1) view;
                iu1Var.R.Ac = im1Var.getMessageObject().i1();
                zv1 zv1Var = iu1Var.R;
                zv1Var.Bc = 4;
                zv1Var.Cc = null;
                im1Var.getMessageObject().r = true;
                im1Var.invalidate();
                return;
            default:
                ((ud6) view).setLoading((CharacterStyle) obj);
                return;
        }
    }

    public au1(ud6 ud6Var, CharacterStyle characterStyle) {
        this.e = ud6Var;
        this.f = characterStyle;
    }
}
