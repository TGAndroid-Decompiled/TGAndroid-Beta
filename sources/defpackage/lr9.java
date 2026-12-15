package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class lr9 {
    public final bp9 a;
    public final int b;
    public final int c;
    public final as9 d;
    public final TL_iv.RichText e;
    public final mr9 f;

    public lr9(mr9 mr9Var, bp9 bp9Var, int i, int i2, as9 as9Var) {
        TL_iv.textButton textbutton;
        this.f = mr9Var;
        this.a = bp9Var;
        this.b = i;
        this.c = i2;
        this.d = as9Var;
        if (as9Var != null && (textbutton = as9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = lv9.f(new SpannableStringBuilder(bp9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        bp9 bp9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (as9.c(inlineButtonType) && (text = (bp9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                mr9 mr9Var = this.f;
                aq9 aq9Var = mr9Var.S3;
                if (aq9Var != null) {
                    aq9Var.d();
                }
                ar9 ar9Var = mr9Var.w3;
                if (ar9Var != null) {
                    ar9Var.e(false);
                }
                bp9Var.setLocked(false);
                for (as9 as9Var : (as9[]) text.getSpans(i, i2, as9.class)) {
                    text.removeSpan(as9Var);
                }
                lv9.n(text, i, i2);
                lv9.m(text, i, i2);
                as9 as9Var2 = this.d;
                if (as9Var2 == null || (textbutton = as9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                as9 as9Var3 = new as9(textbutton);
                as9Var3.a(mr9Var.o3, mr9Var.p3, bp9Var);
                text.setSpan(as9Var3, i, i2, 33);
                as9Var3.d(text);
                bp9Var.setSelection(Math.min(i2, bp9Var.length()));
                mr9Var.R3 = true;
                try {
                    ww3 ww3Var = bp9Var.U1;
                    if (ww3Var != null) {
                        ww3Var.e();
                    }
                    bp9Var.w2 = true;
                    bp9Var.invalidate();
                    bp9Var.requestLayout();
                    bp9Var.f();
                    mr9Var.R3 = false;
                    aq9 aq9Var2 = mr9Var.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.h();
                    }
                    mr9Var.q3.onContentChanged();
                } catch (Throwable th) {
                    mr9Var.R3 = false;
                    throw th;
                }
            }
        }
    }
}
