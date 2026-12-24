package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class a0a {
    public final px9 a;
    public final int b;
    public final int c;
    public final p0a d;
    public final TL_iv.RichText e;
    public final b0a f;

    public a0a(b0a b0aVar, px9 px9Var, int i, int i2, p0a p0aVar) {
        TL_iv.textButton textbutton;
        this.f = b0aVar;
        this.a = px9Var;
        this.b = i;
        this.c = i2;
        this.d = p0aVar;
        if (p0aVar != null && (textbutton = p0aVar.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = y3a.f(new SpannableStringBuilder(px9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        px9 px9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (p0a.c(inlineButtonType) && (text = (px9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                b0a b0aVar = this.f;
                py9 py9Var = b0aVar.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                pz9 pz9Var = b0aVar.y3;
                if (pz9Var != null) {
                    pz9Var.e(false);
                }
                px9Var.setLocked(false);
                for (p0a p0aVar : (p0a[]) text.getSpans(i, i2, p0a.class)) {
                    text.removeSpan(p0aVar);
                }
                y3a.n(text, i, i2);
                y3a.m(text, i, i2);
                p0a p0aVar2 = this.d;
                if (p0aVar2 == null || (textbutton = p0aVar2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                p0a p0aVar3 = new p0a(textbutton);
                p0aVar3.a(b0aVar.q3, b0aVar.r3, px9Var);
                text.setSpan(p0aVar3, i, i2, 33);
                p0aVar3.d(text);
                px9Var.setSelection(Math.min(i2, px9Var.length()));
                b0aVar.T3 = true;
                try {
                    r04 r04Var = px9Var.X1;
                    if (r04Var != null) {
                        r04Var.u();
                    }
                    px9Var.z2 = true;
                    px9Var.invalidate();
                    px9Var.requestLayout();
                    px9Var.f();
                    b0aVar.T3 = false;
                    py9 py9Var2 = b0aVar.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                    b0aVar.s3.onContentChanged();
                } catch (Throwable th) {
                    b0aVar.T3 = false;
                    throw th;
                }
            }
        }
    }
}
