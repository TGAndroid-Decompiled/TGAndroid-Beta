package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class gl9 {
    public final vi9 a;
    public final int b;
    public final int c;
    public final vl9 d;
    public final TL_iv.RichText e;
    public final hl9 f;

    public gl9(hl9 hl9Var, vi9 vi9Var, int i, int i2, vl9 vl9Var) {
        TL_iv.textButton textbutton;
        this.f = hl9Var;
        this.a = vi9Var;
        this.b = i;
        this.c = i2;
        this.d = vl9Var;
        if (vl9Var != null && (textbutton = vl9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = ep9.f(new SpannableStringBuilder(vi9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        vi9 vi9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (vl9.c(inlineButtonType) && (text = (vi9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                hl9 hl9Var = this.f;
                uj9 uj9Var = hl9Var.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                vk9 vk9Var = hl9Var.v3;
                if (vk9Var != null) {
                    vk9Var.e(false);
                }
                vi9Var.setLocked(false);
                for (vl9 vl9Var : (vl9[]) text.getSpans(i, i2, vl9.class)) {
                    text.removeSpan(vl9Var);
                }
                ep9.n(text, i, i2);
                ep9.m(text, i, i2);
                vl9 vl9Var2 = this.d;
                if (vl9Var2 == null || (textbutton = vl9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                vl9 vl9Var3 = new vl9(textbutton);
                vl9Var3.a(hl9Var.n3, hl9Var.o3, vi9Var);
                text.setSpan(vl9Var3, i, i2, 33);
                vl9Var3.d(text);
                vi9Var.setSelection(Math.min(i2, vi9Var.length()));
                hl9Var.Q3 = true;
                try {
                    ev3 ev3Var = vi9Var.U1;
                    if (ev3Var != null) {
                        ev3Var.c();
                    }
                    vi9Var.w2 = true;
                    vi9Var.invalidate();
                    vi9Var.requestLayout();
                    vi9Var.f();
                    hl9Var.Q3 = false;
                    uj9 uj9Var2 = hl9Var.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                    hl9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    hl9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
