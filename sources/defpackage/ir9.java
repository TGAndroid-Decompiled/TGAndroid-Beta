package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ir9 {
    public final yo9 a;
    public final int b;
    public final int c;
    public final xr9 d;
    public final TL_iv.RichText e;
    public final jr9 f;

    public ir9(jr9 jr9Var, yo9 yo9Var, int i, int i2, xr9 xr9Var) {
        TL_iv.textButton textbutton;
        this.f = jr9Var;
        this.a = yo9Var;
        this.b = i;
        this.c = i2;
        this.d = xr9Var;
        if (xr9Var != null && (textbutton = xr9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = hv9.f(new SpannableStringBuilder(yo9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        yo9 yo9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (xr9.c(inlineButtonType) && (text = (yo9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                jr9 jr9Var = this.f;
                xp9 xp9Var = jr9Var.S3;
                if (xp9Var != null) {
                    xp9Var.d();
                }
                xq9 xq9Var = jr9Var.w3;
                if (xq9Var != null) {
                    xq9Var.e(false);
                }
                yo9Var.setLocked(false);
                for (xr9 xr9Var : (xr9[]) text.getSpans(i, i2, xr9.class)) {
                    text.removeSpan(xr9Var);
                }
                hv9.n(text, i, i2);
                hv9.m(text, i, i2);
                xr9 xr9Var2 = this.d;
                if (xr9Var2 == null || (textbutton = xr9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                xr9 xr9Var3 = new xr9(textbutton);
                xr9Var3.a(jr9Var.o3, jr9Var.p3, yo9Var);
                text.setSpan(xr9Var3, i, i2, 33);
                xr9Var3.d(text);
                yo9Var.setSelection(Math.min(i2, yo9Var.length()));
                jr9Var.R3 = true;
                try {
                    vw3 vw3Var = yo9Var.U1;
                    if (vw3Var != null) {
                        vw3Var.e();
                    }
                    yo9Var.w2 = true;
                    yo9Var.invalidate();
                    yo9Var.requestLayout();
                    yo9Var.f();
                    jr9Var.R3 = false;
                    xp9 xp9Var2 = jr9Var.S3;
                    if (xp9Var2 != null) {
                        xp9Var2.h();
                    }
                    jr9Var.q3.onContentChanged();
                } catch (Throwable th) {
                    jr9Var.R3 = false;
                    throw th;
                }
            }
        }
    }
}
