package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class nm9 {
    public final gk9 a;
    public final int b;
    public final int c;
    public final cn9 d;
    public final urc e;
    public final om9 f;

    public nm9(om9 om9Var, gk9 gk9Var, int i, int i2, cn9 cn9Var) {
        TL_iv.textButton textbutton;
        this.f = om9Var;
        this.a = gk9Var;
        this.b = i;
        this.c = i2;
        this.d = cn9Var;
        if (cn9Var != null && (textbutton = cn9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = eq9.f(new SpannableStringBuilder(gk9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        gk9 gk9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (cn9.c(inlineButtonType) && (text = (gk9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                om9 om9Var = this.f;
                dl9 dl9Var = om9Var.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                cm9 cm9Var = om9Var.y3;
                if (cm9Var != null) {
                    cm9Var.e(false);
                }
                gk9Var.setLocked(false);
                for (cn9 cn9Var : (cn9[]) text.getSpans(i, i2, cn9.class)) {
                    text.removeSpan(cn9Var);
                }
                eq9.n(text, i, i2);
                eq9.m(text, i, i2);
                cn9 cn9Var2 = this.d;
                if (cn9Var2 == null || (textbutton = cn9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TLObject();
                }
                cn9 cn9Var3 = new cn9(textbutton);
                cn9Var3.a(om9Var.q3, om9Var.r3, gk9Var);
                text.setSpan(cn9Var3, i, i2, 33);
                cn9Var3.d(text);
                gk9Var.setSelection(Math.min(i2, gk9Var.length()));
                om9Var.T3 = true;
                try {
                    vv3 vv3Var = gk9Var.X1;
                    if (vv3Var != null) {
                        vv3Var.l();
                    }
                    gk9Var.z2 = true;
                    gk9Var.invalidate();
                    gk9Var.requestLayout();
                    gk9Var.f();
                    om9Var.T3 = false;
                    dl9 dl9Var2 = om9Var.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                    om9Var.s3.onContentChanged();
                } catch (Throwable th) {
                    om9Var.T3 = false;
                    throw th;
                }
            }
        }
    }
}
