package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class es9 {
    public final wp9 a;
    public final int b;
    public final int c;
    public final ts9 d;
    public final TL_iv.RichText e;
    public final fs9 f;

    public es9(fs9 fs9Var, wp9 wp9Var, int i, int i2, ts9 ts9Var) {
        TL_iv.textButton textbutton;
        this.f = fs9Var;
        this.a = wp9Var;
        this.b = i;
        this.c = i2;
        this.d = ts9Var;
        if (ts9Var != null && (textbutton = ts9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = dw9.f(new SpannableStringBuilder(wp9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        wp9 wp9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (ts9.c(inlineButtonType) && (text = (wp9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                fs9 fs9Var = this.f;
                uq9 uq9Var = fs9Var.U3;
                if (uq9Var != null) {
                    uq9Var.d();
                }
                tr9 tr9Var = fs9Var.y3;
                if (tr9Var != null) {
                    tr9Var.e(false);
                }
                wp9Var.setLocked(false);
                for (ts9 ts9Var : (ts9[]) text.getSpans(i, i2, ts9.class)) {
                    text.removeSpan(ts9Var);
                }
                dw9.n(text, i, i2);
                dw9.m(text, i, i2);
                ts9 ts9Var2 = this.d;
                if (ts9Var2 == null || (textbutton = ts9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TLObject();
                }
                ts9 ts9Var3 = new ts9(textbutton);
                ts9Var3.a(fs9Var.q3, fs9Var.r3, wp9Var);
                text.setSpan(ts9Var3, i, i2, 33);
                ts9Var3.d(text);
                wp9Var.setSelection(Math.min(i2, wp9Var.length()));
                fs9Var.T3 = true;
                try {
                    mx3 mx3Var = wp9Var.X1;
                    if (mx3Var != null) {
                        mx3Var.l();
                    }
                    wp9Var.z2 = true;
                    wp9Var.invalidate();
                    wp9Var.requestLayout();
                    wp9Var.f();
                    fs9Var.T3 = false;
                    uq9 uq9Var2 = fs9Var.U3;
                    if (uq9Var2 != null) {
                        uq9Var2.h();
                    }
                    fs9Var.s3.onContentChanged();
                } catch (Throwable th) {
                    fs9Var.T3 = false;
                    throw th;
                }
            }
        }
    }
}
