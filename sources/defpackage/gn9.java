package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class gn9 {
    public final wk9 a;
    public final int b;
    public final int c;
    public final vn9 d;
    public final TL_iv.RichText e;
    public final hn9 f;

    public gn9(hn9 hn9Var, wk9 wk9Var, int i, int i2, vn9 vn9Var) {
        TL_iv.textButton textbutton;
        this.f = hn9Var;
        this.a = wk9Var;
        this.b = i;
        this.c = i2;
        this.d = vn9Var;
        if (vn9Var != null && (textbutton = vn9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = fr9.f(new SpannableStringBuilder(wk9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        wk9 wk9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (vn9.c(inlineButtonType) && (text = (wk9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                hn9 hn9Var = this.f;
                ul9 ul9Var = hn9Var.R3;
                if (ul9Var != null) {
                    ul9Var.d();
                }
                vm9 vm9Var = hn9Var.v3;
                if (vm9Var != null) {
                    vm9Var.e(false);
                }
                wk9Var.setLocked(false);
                for (vn9 vn9Var : (vn9[]) text.getSpans(i, i2, vn9.class)) {
                    text.removeSpan(vn9Var);
                }
                fr9.n(text, i, i2);
                fr9.m(text, i, i2);
                vn9 vn9Var2 = this.d;
                if (vn9Var2 == null || (textbutton = vn9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                vn9 vn9Var3 = new vn9(textbutton);
                vn9Var3.a(hn9Var.n3, hn9Var.o3, wk9Var);
                text.setSpan(vn9Var3, i, i2, 33);
                vn9Var3.d(text);
                wk9Var.setSelection(Math.min(i2, wk9Var.length()));
                hn9Var.Q3 = true;
                try {
                    ev3 ev3Var = wk9Var.U1;
                    if (ev3Var != null) {
                        ev3Var.e();
                    }
                    wk9Var.w2 = true;
                    wk9Var.invalidate();
                    wk9Var.requestLayout();
                    wk9Var.f();
                    hn9Var.Q3 = false;
                    ul9 ul9Var2 = hn9Var.R3;
                    if (ul9Var2 != null) {
                        ul9Var2.h();
                    }
                    hn9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    hn9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
