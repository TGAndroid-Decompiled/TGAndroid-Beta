package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class jy9 {
    public final yv9 a;
    public final int b;
    public final int c;
    public final yy9 d;
    public final TL_iv.RichText e;
    public final ky9 f;

    public jy9(ky9 ky9Var, yv9 yv9Var, int i, int i2, yy9 yy9Var) {
        TL_iv.textButton textbutton;
        this.f = ky9Var;
        this.a = yv9Var;
        this.b = i;
        this.c = i2;
        this.d = yy9Var;
        if (yy9Var != null && (textbutton = yy9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = i2a.f(new SpannableStringBuilder(yv9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        yv9 yv9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (yy9.c(inlineButtonType) && (text = (yv9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                ky9 ky9Var = this.f;
                xw9 xw9Var = ky9Var.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                xx9 xx9Var = ky9Var.z3;
                if (xx9Var != null) {
                    xx9Var.e(false);
                }
                yv9Var.setLocked(false);
                for (yy9 yy9Var : (yy9[]) text.getSpans(i, i2, yy9.class)) {
                    text.removeSpan(yy9Var);
                }
                i2a.n(text, i, i2);
                i2a.m(text, i, i2);
                yy9 yy9Var2 = this.d;
                if (yy9Var2 == null || (textbutton = yy9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                yy9 yy9Var3 = new yy9(textbutton);
                yy9Var3.a(ky9Var.r3, ky9Var.s3, yv9Var);
                text.setSpan(yy9Var3, i, i2, 33);
                yy9Var3.d(text);
                yv9Var.setSelection(Math.min(i2, yv9Var.length()));
                ky9Var.U3 = true;
                try {
                    jz3 jz3Var = yv9Var.X1;
                    if (jz3Var != null) {
                        jz3Var.i();
                    }
                    yv9Var.z2 = true;
                    yv9Var.invalidate();
                    yv9Var.requestLayout();
                    yv9Var.f();
                    ky9Var.U3 = false;
                    xw9 xw9Var2 = ky9Var.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                    ky9Var.t3.onContentChanged();
                } catch (Throwable th) {
                    ky9Var.U3 = false;
                    throw th;
                }
            }
        }
    }
}
