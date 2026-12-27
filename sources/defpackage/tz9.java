package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class tz9 {
    public final ix9 a;
    public final int b;
    public final int c;
    public final i0a d;
    public final TL_iv.RichText e;
    public final uz9 f;

    public tz9(uz9 uz9Var, ix9 ix9Var, int i, int i2, i0a i0aVar) {
        TL_iv.textButton textbutton;
        this.f = uz9Var;
        this.a = ix9Var;
        this.b = i;
        this.c = i2;
        this.d = i0aVar;
        if (i0aVar != null && (textbutton = i0aVar.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = r3a.f(new SpannableStringBuilder(ix9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        ix9 ix9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (i0a.c(inlineButtonType) && (text = (ix9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                uz9 uz9Var = this.f;
                iy9 iy9Var = uz9Var.U3;
                if (iy9Var != null) {
                    iy9Var.d();
                }
                iz9 iz9Var = uz9Var.y3;
                if (iz9Var != null) {
                    iz9Var.e(false);
                }
                ix9Var.setLocked(false);
                for (i0a i0aVar : (i0a[]) text.getSpans(i, i2, i0a.class)) {
                    text.removeSpan(i0aVar);
                }
                r3a.n(text, i, i2);
                r3a.m(text, i, i2);
                i0a i0aVar2 = this.d;
                if (i0aVar2 == null || (textbutton = i0aVar2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                i0a i0aVar3 = new i0a(textbutton);
                i0aVar3.a(uz9Var.q3, uz9Var.r3, ix9Var);
                text.setSpan(i0aVar3, i, i2, 33);
                i0aVar3.d(text);
                ix9Var.setSelection(Math.min(i2, ix9Var.length()));
                uz9Var.T3 = true;
                try {
                    m04 m04Var = ix9Var.X1;
                    if (m04Var != null) {
                        m04Var.h();
                    }
                    ix9Var.z2 = true;
                    ix9Var.invalidate();
                    ix9Var.requestLayout();
                    ix9Var.f();
                    uz9Var.T3 = false;
                    iy9 iy9Var2 = uz9Var.U3;
                    if (iy9Var2 != null) {
                        iy9Var2.h();
                    }
                    uz9Var.s3.onContentChanged();
                } catch (Throwable th) {
                    uz9Var.T3 = false;
                    throw th;
                }
            }
        }
    }
}
