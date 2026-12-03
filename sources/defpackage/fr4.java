package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class fr4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final osb c;
    public final boolean d;

    public fr4(fr4 fr4Var, boolean z) {
        super(fr4Var.a);
        this.a = fr4Var.a;
        this.b = fr4Var.b;
        this.c = fr4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            fr4[] fr4VarArr = (fr4[]) spanned.getSpans(0, spanned.length(), fr4.class);
            int length = fr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                fr4 fr4Var = fr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = fr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (fr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(fr4Var);
                    int spanEnd = r4.getSpanEnd(fr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = of6.A(fr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = fr4Var.a;
                        }
                        r4.removeSpan(fr4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new fr4(fr4Var, z), spanStart, str.length() + spanStart, 33);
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
        osb osbVar = this.c;
        if (osbVar != null) {
            osbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public fr4(String str, osb osbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = osbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
