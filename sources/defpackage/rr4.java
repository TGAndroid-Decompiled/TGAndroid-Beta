package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class rr4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final jub c;
    public final boolean d;

    public rr4(rr4 rr4Var, boolean z) {
        super(rr4Var.a);
        this.a = rr4Var.a;
        this.b = rr4Var.b;
        this.c = rr4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            rr4[] rr4VarArr = (rr4[]) spanned.getSpans(0, spanned.length(), rr4.class);
            int length = rr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                rr4 rr4Var = rr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = rr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (rr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(rr4Var);
                    int spanEnd = r4.getSpanEnd(rr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = fg6.A(rr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = rr4Var.a;
                        }
                        r4.removeSpan(rr4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new rr4(rr4Var, z), spanStart, str.length() + spanStart, 33);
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
        jub jubVar = this.c;
        if (jubVar != null) {
            jubVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public rr4(String str, jub jubVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = jubVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
