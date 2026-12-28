package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class lq9 {
    public final do9 a;
    public final int b;
    public final int c;
    public final ar9 d;
    public final TL_iv.RichText e;
    public final mq9 f;

    public lq9(mq9 mq9Var, do9 do9Var, int i, int i2, ar9 ar9Var) {
        TL_iv.textButton textbutton;
        this.f = mq9Var;
        this.a = do9Var;
        this.b = i;
        this.c = i2;
        this.d = ar9Var;
        if (ar9Var != null && (textbutton = ar9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = ju9.f(new SpannableStringBuilder(do9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        do9 do9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (ar9.c(inlineButtonType) && (text = (do9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                mq9 mq9Var = this.f;
                bp9 bp9Var = mq9Var.U3;
                if (bp9Var != null) {
                    bp9Var.d();
                }
                aq9 aq9Var = mq9Var.y3;
                if (aq9Var != null) {
                    aq9Var.e(false);
                }
                do9Var.setLocked(false);
                for (ar9 ar9Var : (ar9[]) text.getSpans(i, i2, ar9.class)) {
                    text.removeSpan(ar9Var);
                }
                ju9.n(text, i, i2);
                ju9.m(text, i, i2);
                ar9 ar9Var2 = this.d;
                if (ar9Var2 == null || (textbutton = ar9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TLObject();
                }
                ar9 ar9Var3 = new ar9(textbutton);
                ar9Var3.a(mq9Var.q3, mq9Var.r3, do9Var);
                text.setSpan(ar9Var3, i, i2, 33);
                ar9Var3.d(text);
                do9Var.setSelection(Math.min(i2, do9Var.length()));
                mq9Var.T3 = true;
                try {
                    lx3 lx3Var = do9Var.X1;
                    if (lx3Var != null) {
                        lx3Var.l();
                    }
                    do9Var.z2 = true;
                    do9Var.invalidate();
                    do9Var.requestLayout();
                    do9Var.f();
                    mq9Var.T3 = false;
                    bp9 bp9Var2 = mq9Var.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                    mq9Var.s3.onContentChanged();
                } catch (Throwable th) {
                    mq9Var.T3 = false;
                    throw th;
                }
            }
        }
    }
}
