package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cp9 {
    public final tm9 a;
    public final int b;
    public final int c;
    public final rp9 d;
    public final TL_iv.RichText e;
    public final dp9 f;

    public cp9(dp9 dp9Var, tm9 tm9Var, int i, int i2, rp9 rp9Var) {
        TL_iv.textButton textbutton;
        this.f = dp9Var;
        this.a = tm9Var;
        this.b = i;
        this.c = i2;
        this.d = rp9Var;
        if (rp9Var != null && (textbutton = rp9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = bt9.f(new SpannableStringBuilder(tm9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        tm9 tm9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (rp9.c(inlineButtonType) && (text = (tm9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                dp9 dp9Var = this.f;
                rn9 rn9Var = dp9Var.R3;
                if (rn9Var != null) {
                    rn9Var.d();
                }
                ro9 ro9Var = dp9Var.v3;
                if (ro9Var != null) {
                    ro9Var.e(false);
                }
                tm9Var.setLocked(false);
                for (rp9 rp9Var : (rp9[]) text.getSpans(i, i2, rp9.class)) {
                    text.removeSpan(rp9Var);
                }
                bt9.n(text, i, i2);
                bt9.m(text, i, i2);
                rp9 rp9Var2 = this.d;
                if (rp9Var2 == null || (textbutton = rp9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                rp9 rp9Var3 = new rp9(textbutton);
                rp9Var3.a(dp9Var.n3, dp9Var.o3, tm9Var);
                text.setSpan(rp9Var3, i, i2, 33);
                rp9Var3.d(text);
                tm9Var.setSelection(Math.min(i2, tm9Var.length()));
                dp9Var.Q3 = true;
                try {
                    zv3 zv3Var = tm9Var.U1;
                    if (zv3Var != null) {
                        zv3Var.e();
                    }
                    tm9Var.w2 = true;
                    tm9Var.invalidate();
                    tm9Var.requestLayout();
                    tm9Var.f();
                    dp9Var.Q3 = false;
                    rn9 rn9Var2 = dp9Var.R3;
                    if (rn9Var2 != null) {
                        rn9Var2.h();
                    }
                    dp9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    dp9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
