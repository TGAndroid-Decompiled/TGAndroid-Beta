package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class jr9 {
    public final zo9 a;
    public final int b;
    public final int c;
    public final yr9 d;
    public final TL_iv.RichText e;
    public final kr9 f;

    public jr9(kr9 kr9Var, zo9 zo9Var, int i, int i2, yr9 yr9Var) {
        TL_iv.textButton textbutton;
        this.f = kr9Var;
        this.a = zo9Var;
        this.b = i;
        this.c = i2;
        this.d = yr9Var;
        if (yr9Var != null && (textbutton = yr9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = iv9.f(new SpannableStringBuilder(zo9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        zo9 zo9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (yr9.c(inlineButtonType) && (text = (zo9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                kr9 kr9Var = this.f;
                yp9 yp9Var = kr9Var.S3;
                if (yp9Var != null) {
                    yp9Var.d();
                }
                yq9 yq9Var = kr9Var.w3;
                if (yq9Var != null) {
                    yq9Var.e(false);
                }
                zo9Var.setLocked(false);
                for (yr9 yr9Var : (yr9[]) text.getSpans(i, i2, yr9.class)) {
                    text.removeSpan(yr9Var);
                }
                iv9.n(text, i, i2);
                iv9.m(text, i, i2);
                yr9 yr9Var2 = this.d;
                if (yr9Var2 == null || (textbutton = yr9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                yr9 yr9Var3 = new yr9(textbutton);
                yr9Var3.a(kr9Var.o3, kr9Var.p3, zo9Var);
                text.setSpan(yr9Var3, i, i2, 33);
                yr9Var3.d(text);
                zo9Var.setSelection(Math.min(i2, zo9Var.length()));
                kr9Var.R3 = true;
                try {
                    ww3 ww3Var = zo9Var.U1;
                    if (ww3Var != null) {
                        ww3Var.e();
                    }
                    zo9Var.w2 = true;
                    zo9Var.invalidate();
                    zo9Var.requestLayout();
                    zo9Var.f();
                    kr9Var.R3 = false;
                    yp9 yp9Var2 = kr9Var.S3;
                    if (yp9Var2 != null) {
                        yp9Var2.h();
                    }
                    kr9Var.q3.onContentChanged();
                } catch (Throwable th) {
                    kr9Var.R3 = false;
                    throw th;
                }
            }
        }
    }
}
