package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class hr4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final psb c;
    public final boolean d;

    public hr4(hr4 hr4Var, boolean z) {
        super(hr4Var.a);
        this.a = hr4Var.a;
        this.b = hr4Var.b;
        this.c = hr4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            hr4[] hr4VarArr = (hr4[]) spanned.getSpans(0, spanned.length(), hr4.class);
            int length = hr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                hr4 hr4Var = hr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = hr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (hr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(hr4Var);
                    int spanEnd = r4.getSpanEnd(hr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = qf6.A(hr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = hr4Var.a;
                        }
                        r4.removeSpan(hr4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new hr4(hr4Var, z), spanStart, str.length() + spanStart, 33);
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
        psb psbVar = this.c;
        if (psbVar != null) {
            psbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public hr4(String str, psb psbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = psbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
