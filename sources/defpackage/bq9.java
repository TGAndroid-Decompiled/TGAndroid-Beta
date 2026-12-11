package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class bq9 {
    public final pn9 a;
    public final int b;
    public final int c;
    public final qq9 d;
    public final TL_iv.RichText e;
    public final cq9 f;

    public bq9(cq9 cq9Var, pn9 pn9Var, int i, int i2, qq9 qq9Var) {
        TL_iv.textButton textbutton;
        this.f = cq9Var;
        this.a = pn9Var;
        this.b = i;
        this.c = i2;
        this.d = qq9Var;
        if (qq9Var != null && (textbutton = qq9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = zt9.f(new SpannableStringBuilder(pn9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        pn9 pn9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (qq9.c(inlineButtonType) && (text = (pn9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                cq9 cq9Var = this.f;
                oo9 oo9Var = cq9Var.S3;
                if (oo9Var != null) {
                    oo9Var.d();
                }
                qp9 qp9Var = cq9Var.w3;
                if (qp9Var != null) {
                    qp9Var.e(false);
                }
                pn9Var.setLocked(false);
                for (qq9 qq9Var : (qq9[]) text.getSpans(i, i2, qq9.class)) {
                    text.removeSpan(qq9Var);
                }
                zt9.n(text, i, i2);
                zt9.m(text, i, i2);
                qq9 qq9Var2 = this.d;
                if (qq9Var2 == null || (textbutton = qq9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                qq9 qq9Var3 = new qq9(textbutton);
                qq9Var3.a(cq9Var.o3, cq9Var.p3, pn9Var);
                text.setSpan(qq9Var3, i, i2, 33);
                qq9Var3.d(text);
                pn9Var.setSelection(Math.min(i2, pn9Var.length()));
                cq9Var.R3 = true;
                try {
                    fw3 fw3Var = pn9Var.U1;
                    if (fw3Var != null) {
                        fw3Var.l();
                    }
                    pn9Var.w2 = true;
                    pn9Var.invalidate();
                    pn9Var.requestLayout();
                    pn9Var.f();
                    cq9Var.R3 = false;
                    oo9 oo9Var2 = cq9Var.S3;
                    if (oo9Var2 != null) {
                        oo9Var2.h();
                    }
                    cq9Var.q3.onContentChanged();
                } catch (Throwable th) {
                    cq9Var.R3 = false;
                    throw th;
                }
            }
        }
    }
}
