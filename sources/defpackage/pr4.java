package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class pr4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final cub c;
    public final boolean d;

    public pr4(pr4 pr4Var, boolean z) {
        super(pr4Var.a);
        this.a = pr4Var.a;
        this.b = pr4Var.b;
        this.c = pr4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            pr4[] pr4VarArr = (pr4[]) spanned.getSpans(0, spanned.length(), pr4.class);
            int length = pr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                pr4 pr4Var = pr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = pr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (pr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(pr4Var);
                    int spanEnd = r4.getSpanEnd(pr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = ag6.A(pr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = pr4Var.a;
                        }
                        r4.removeSpan(pr4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new pr4(pr4Var, z), spanStart, str.length() + spanStart, 33);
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
        cub cubVar = this.c;
        if (cubVar != null) {
            cubVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public pr4(String str, cub cubVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = cubVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
