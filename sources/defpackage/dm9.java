package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class dm9 {
    public final tj9 a;
    public final int b;
    public final int c;
    public final sm9 d;
    public final TL_iv.RichText e;
    public final em9 f;

    public dm9(em9 em9Var, tj9 tj9Var, int i, int i2, sm9 sm9Var) {
        TL_iv.textButton textbutton;
        this.f = em9Var;
        this.a = tj9Var;
        this.b = i;
        this.c = i2;
        this.d = sm9Var;
        if (sm9Var != null && (textbutton = sm9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = cq9.f(new SpannableStringBuilder(tj9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        tj9 tj9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (sm9.c(inlineButtonType) && (text = (tj9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                em9 em9Var = this.f;
                rk9 rk9Var = em9Var.R3;
                if (rk9Var != null) {
                    rk9Var.d();
                }
                sl9 sl9Var = em9Var.v3;
                if (sl9Var != null) {
                    sl9Var.e(false);
                }
                tj9Var.setLocked(false);
                for (sm9 sm9Var : (sm9[]) text.getSpans(i, i2, sm9.class)) {
                    text.removeSpan(sm9Var);
                }
                cq9.n(text, i, i2);
                cq9.m(text, i, i2);
                sm9 sm9Var2 = this.d;
                if (sm9Var2 == null || (textbutton = sm9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                sm9 sm9Var3 = new sm9(textbutton);
                sm9Var3.a(em9Var.n3, em9Var.o3, tj9Var);
                text.setSpan(sm9Var3, i, i2, 33);
                sm9Var3.d(text);
                tj9Var.setSelection(Math.min(i2, tj9Var.length()));
                em9Var.Q3 = true;
                try {
                    ju3 ju3Var = tj9Var.U1;
                    if (ju3Var != null) {
                        ju3Var.n();
                    }
                    tj9Var.w2 = true;
                    tj9Var.invalidate();
                    tj9Var.requestLayout();
                    tj9Var.f();
                    em9Var.Q3 = false;
                    rk9 rk9Var2 = em9Var.R3;
                    if (rk9Var2 != null) {
                        rk9Var2.h();
                    }
                    em9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    em9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
