package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class gt4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final she c;
    public final boolean d;

    public gt4(gt4 gt4Var, boolean z) {
        super(gt4Var.a);
        this.a = gt4Var.a;
        this.b = gt4Var.b;
        this.c = gt4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            gt4[] gt4VarArr = (gt4[]) spanned.getSpans(0, spanned.length(), gt4.class);
            int length = gt4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                gt4 gt4Var = gt4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = gt4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (gt4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(gt4Var);
                    int spanEnd = r4.getSpanEnd(gt4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = ki6.A(gt4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = gt4Var.a;
                        }
                        r4.removeSpan(gt4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new gt4(gt4Var, z), spanStart, str.length() + spanStart, 33);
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
        she sheVar = this.c;
        if (sheVar != null) {
            sheVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public gt4(String str, she sheVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = sheVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
