package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class np9 {
    public final en9 a;
    public final int b;
    public final int c;
    public final cq9 d;
    public final TL_iv.RichText e;
    public final op9 f;

    public np9(op9 op9Var, en9 en9Var, int i, int i2, cq9 cq9Var) {
        TL_iv.textButton textbutton;
        this.f = op9Var;
        this.a = en9Var;
        this.b = i;
        this.c = i2;
        this.d = cq9Var;
        if (cq9Var != null && (textbutton = cq9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = mt9.f(new SpannableStringBuilder(en9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        en9 en9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (cq9.c(inlineButtonType) && (text = (en9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                op9 op9Var = this.f;
                co9 co9Var = op9Var.S3;
                if (co9Var != null) {
                    co9Var.d();
                }
                cp9 cp9Var = op9Var.w3;
                if (cp9Var != null) {
                    cp9Var.e(false);
                }
                en9Var.setLocked(false);
                for (cq9 cq9Var : (cq9[]) text.getSpans(i, i2, cq9.class)) {
                    text.removeSpan(cq9Var);
                }
                mt9.n(text, i, i2);
                mt9.m(text, i, i2);
                cq9 cq9Var2 = this.d;
                if (cq9Var2 == null || (textbutton = cq9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                cq9 cq9Var3 = new cq9(textbutton);
                cq9Var3.a(op9Var.o3, op9Var.p3, en9Var);
                text.setSpan(cq9Var3, i, i2, 33);
                cq9Var3.d(text);
                en9Var.setSelection(Math.min(i2, en9Var.length()));
                op9Var.R3 = true;
                try {
                    dw3 dw3Var = en9Var.U1;
                    if (dw3Var != null) {
                        dw3Var.n();
                    }
                    en9Var.w2 = true;
                    en9Var.invalidate();
                    en9Var.requestLayout();
                    en9Var.f();
                    op9Var.R3 = false;
                    co9 co9Var2 = op9Var.S3;
                    if (co9Var2 != null) {
                        co9Var2.h();
                    }
                    op9Var.q3.onContentChanged();
                } catch (Throwable th) {
                    op9Var.R3 = false;
                    throw th;
                }
            }
        }
    }
}
