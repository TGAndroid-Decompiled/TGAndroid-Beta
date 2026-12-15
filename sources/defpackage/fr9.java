package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class fr9 {
    public final vo9 a;
    public final int b;
    public final int c;
    public final ur9 d;
    public final TL_iv.RichText e;
    public final gr9 f;

    public fr9(gr9 gr9Var, vo9 vo9Var, int i, int i2, ur9 ur9Var) {
        TL_iv.textButton textbutton;
        this.f = gr9Var;
        this.a = vo9Var;
        this.b = i;
        this.c = i2;
        this.d = ur9Var;
        if (ur9Var != null && (textbutton = ur9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = ev9.f(new SpannableStringBuilder(vo9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        vo9 vo9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (ur9.c(inlineButtonType) && (text = (vo9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                gr9 gr9Var = this.f;
                tp9 tp9Var = gr9Var.S3;
                if (tp9Var != null) {
                    tp9Var.d();
                }
                uq9 uq9Var = gr9Var.w3;
                if (uq9Var != null) {
                    uq9Var.e(false);
                }
                vo9Var.setLocked(false);
                for (ur9 ur9Var : (ur9[]) text.getSpans(i, i2, ur9.class)) {
                    text.removeSpan(ur9Var);
                }
                ev9.n(text, i, i2);
                ev9.m(text, i, i2);
                ur9 ur9Var2 = this.d;
                if (ur9Var2 == null || (textbutton = ur9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                ur9 ur9Var3 = new ur9(textbutton);
                ur9Var3.a(gr9Var.o3, gr9Var.p3, vo9Var);
                text.setSpan(ur9Var3, i, i2, 33);
                ur9Var3.d(text);
                vo9Var.setSelection(Math.min(i2, vo9Var.length()));
                gr9Var.R3 = true;
                try {
                    tw3 tw3Var = vo9Var.U1;
                    if (tw3Var != null) {
                        tw3Var.e();
                    }
                    vo9Var.w2 = true;
                    vo9Var.invalidate();
                    vo9Var.requestLayout();
                    vo9Var.f();
                    gr9Var.R3 = false;
                    tp9 tp9Var2 = gr9Var.S3;
                    if (tp9Var2 != null) {
                        tp9Var2.h();
                    }
                    gr9Var.q3.onContentChanged();
                } catch (Throwable th) {
                    gr9Var.R3 = false;
                    throw th;
                }
            }
        }
    }
}
