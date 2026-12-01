package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class dn9 {
    public final tk9 a;
    public final int b;
    public final int c;
    public final sn9 d;
    public final TL_iv.RichText e;
    public final en9 f;

    public dn9(en9 en9Var, tk9 tk9Var, int i, int i2, sn9 sn9Var) {
        TL_iv.textButton textbutton;
        this.f = en9Var;
        this.a = tk9Var;
        this.b = i;
        this.c = i2;
        this.d = sn9Var;
        if (sn9Var != null && (textbutton = sn9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = cr9.f(new SpannableStringBuilder(tk9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        tk9 tk9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (sn9.c(inlineButtonType) && (text = (tk9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                en9 en9Var = this.f;
                rl9 rl9Var = en9Var.R3;
                if (rl9Var != null) {
                    rl9Var.d();
                }
                sm9 sm9Var = en9Var.v3;
                if (sm9Var != null) {
                    sm9Var.e(false);
                }
                tk9Var.setLocked(false);
                for (sn9 sn9Var : (sn9[]) text.getSpans(i, i2, sn9.class)) {
                    text.removeSpan(sn9Var);
                }
                cr9.n(text, i, i2);
                cr9.m(text, i, i2);
                sn9 sn9Var2 = this.d;
                if (sn9Var2 == null || (textbutton = sn9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                sn9 sn9Var3 = new sn9(textbutton);
                sn9Var3.a(en9Var.n3, en9Var.o3, tk9Var);
                text.setSpan(sn9Var3, i, i2, 33);
                sn9Var3.d(text);
                tk9Var.setSelection(Math.min(i2, tk9Var.length()));
                en9Var.Q3 = true;
                try {
                    dv3 dv3Var = tk9Var.U1;
                    if (dv3Var != null) {
                        dv3Var.e();
                    }
                    tk9Var.w2 = true;
                    tk9Var.invalidate();
                    tk9Var.requestLayout();
                    tk9Var.f();
                    en9Var.Q3 = false;
                    rl9 rl9Var2 = en9Var.R3;
                    if (rl9Var2 != null) {
                        rl9Var2.h();
                    }
                    en9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    en9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
