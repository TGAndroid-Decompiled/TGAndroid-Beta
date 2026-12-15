package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ls4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final xwb c;
    public final boolean d;

    public ls4(ls4 ls4Var, boolean z) {
        super(ls4Var.a);
        this.a = ls4Var.a;
        this.b = ls4Var.b;
        this.c = ls4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            ls4[] ls4VarArr = (ls4[]) spanned.getSpans(0, spanned.length(), ls4.class);
            int length = ls4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                ls4 ls4Var = ls4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ls4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (ls4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(ls4Var);
                    int spanEnd = r4.getSpanEnd(ls4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = ii6.A(ls4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = ls4Var.a;
                        }
                        r4.removeSpan(ls4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new ls4(ls4Var, z), spanStart, str.length() + spanStart, 33);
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
        xwb xwbVar = this.c;
        if (xwbVar != null) {
            xwbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public ls4(String str, xwb xwbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = xwbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
