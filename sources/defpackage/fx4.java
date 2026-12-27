package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class fx4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final gqd c;
    public final boolean d;

    public fx4(fx4 fx4Var, boolean z) {
        super(fx4Var.a);
        this.a = fx4Var.a;
        this.b = fx4Var.b;
        this.c = fx4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            fx4[] fx4VarArr = (fx4[]) spanned.getSpans(0, spanned.length(), fx4.class);
            int length = fx4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                fx4 fx4Var = fx4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = fx4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (fx4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(fx4Var);
                    int spanEnd = r4.getSpanEnd(fx4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = qo6.A(fx4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = fx4Var.a;
                        }
                        r4.removeSpan(fx4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new fx4(fx4Var, z), spanStart, str.length() + spanStart, 33);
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
        gqd gqdVar = this.c;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public fx4(String str, gqd gqdVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = gqdVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
