package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
public final class tq4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final sec b;
    public final qte c;
    public final boolean d;

    public tq4(tq4 tq4Var, boolean z) {
        super(tq4Var.a);
        this.a = tq4Var.a;
        this.b = tq4Var.b;
        this.c = tq4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            tq4[] tq4VarArr = (tq4[]) spanned.getSpans(0, spanned.length(), tq4.class);
            int length = tq4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                tq4 tq4Var = tq4VarArr[i];
                sec secVar = tq4Var.b;
                if (secVar.flags != 0 && (tq4Var.d != z || (z && secVar.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(tq4Var);
                    int spanEnd = r4.getSpanEnd(tq4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = rf6.A(tq4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = tq4Var.a;
                        }
                        r4.removeSpan(tq4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new tq4(tq4Var, z), spanStart, str.length() + spanStart, 33);
                    }
                }
                i++;
                r4 = r4;
            }
        }
        return charSequence;
    }

    public static CharSequence b(SpannableStringBuilder spannableStringBuilder) {
        return a(spannableStringBuilder, false);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        boolean z;
        int i = textPaint.linkColor;
        int color = textPaint.getColor();
        super.updateDrawState(textPaint);
        qte qteVar = this.c;
        if (qteVar != null) {
            qteVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public tq4(String str, qte qteVar, sec secVar) {
        super(str);
        this.a = str;
        this.b = secVar;
        this.c = qteVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
