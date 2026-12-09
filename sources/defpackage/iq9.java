package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class iq9 {
    public final yn9 a;
    public final int b;
    public final int c;
    public final xq9 d;
    public final TL_iv.RichText e;
    public final jq9 f;

    public iq9(jq9 jq9Var, yn9 yn9Var, int i, int i2, xq9 xq9Var) {
        TL_iv.textButton textbutton;
        this.f = jq9Var;
        this.a = yn9Var;
        this.b = i;
        this.c = i2;
        this.d = xq9Var;
        if (xq9Var != null && (textbutton = xq9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = hu9.f(new SpannableStringBuilder(yn9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        yn9 yn9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (xq9.c(inlineButtonType) && (text = (yn9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                jq9 jq9Var = this.f;
                wo9 wo9Var = jq9Var.S3;
                if (wo9Var != null) {
                    wo9Var.d();
                }
                xp9 xp9Var = jq9Var.w3;
                if (xp9Var != null) {
                    xp9Var.e(false);
                }
                yn9Var.setLocked(false);
                for (xq9 xq9Var : (xq9[]) text.getSpans(i, i2, xq9.class)) {
                    text.removeSpan(xq9Var);
                }
                hu9.n(text, i, i2);
                hu9.m(text, i, i2);
                xq9 xq9Var2 = this.d;
                if (xq9Var2 == null || (textbutton = xq9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                xq9 xq9Var3 = new xq9(textbutton);
                xq9Var3.a(jq9Var.o3, jq9Var.p3, yn9Var);
                text.setSpan(xq9Var3, i, i2, 33);
                xq9Var3.d(text);
                yn9Var.setSelection(Math.min(i2, yn9Var.length()));
                jq9Var.R3 = true;
                try {
                    hw3 hw3Var = yn9Var.U1;
                    if (hw3Var != null) {
                        hw3Var.o();
                    }
                    yn9Var.w2 = true;
                    yn9Var.invalidate();
                    yn9Var.requestLayout();
                    yn9Var.f();
                    jq9Var.R3 = false;
                    wo9 wo9Var2 = jq9Var.S3;
                    if (wo9Var2 != null) {
                        wo9Var2.h();
                    }
                    jq9Var.q3.onContentChanged();
                } catch (Throwable th) {
                    jq9Var.R3 = false;
                    throw th;
                }
            }
        }
    }
}
