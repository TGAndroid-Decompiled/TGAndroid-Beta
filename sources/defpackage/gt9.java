package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class gt9 {
    public final wq9 a;
    public final int b;
    public final int c;
    public final vt9 d;
    public final TL_iv.RichText e;
    public final ht9 f;

    public gt9(ht9 ht9Var, wq9 wq9Var, int i, int i2, vt9 vt9Var) {
        TL_iv.textButton textbutton;
        this.f = ht9Var;
        this.a = wq9Var;
        this.b = i;
        this.c = i2;
        this.d = vt9Var;
        if (vt9Var != null && (textbutton = vt9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = fx9.f(new SpannableStringBuilder(wq9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        wq9 wq9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (vt9.c(inlineButtonType) && (text = (wq9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                ht9 ht9Var = this.f;
                wr9 wr9Var = ht9Var.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                vs9 vs9Var = ht9Var.v3;
                if (vs9Var != null) {
                    vs9Var.e(false);
                }
                wq9Var.setLocked(false);
                for (vt9 vt9Var : (vt9[]) text.getSpans(i, i2, vt9.class)) {
                    text.removeSpan(vt9Var);
                }
                fx9.n(text, i, i2);
                fx9.m(text, i, i2);
                vt9 vt9Var2 = this.d;
                if (vt9Var2 == null || (textbutton = vt9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                vt9 vt9Var3 = new vt9(textbutton);
                vt9Var3.a(ht9Var.n3, ht9Var.o3, wq9Var);
                text.setSpan(vt9Var3, i, i2, 33);
                vt9Var3.d(text);
                wq9Var.setSelection(Math.min(i2, wq9Var.length()));
                ht9Var.Q3 = true;
                try {
                    xw3 xw3Var = wq9Var.U1;
                    if (xw3Var != null) {
                        xw3Var.p();
                    }
                    wq9Var.w2 = true;
                    wq9Var.invalidate();
                    wq9Var.requestLayout();
                    wq9Var.f();
                    ht9Var.Q3 = false;
                    wr9 wr9Var2 = ht9Var.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    ht9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    ht9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
