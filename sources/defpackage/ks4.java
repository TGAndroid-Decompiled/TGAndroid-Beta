package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ks4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final vwb c;
    public final boolean d;

    public ks4(ks4 ks4Var, boolean z) {
        super(ks4Var.a);
        this.a = ks4Var.a;
        this.b = ks4Var.b;
        this.c = ks4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            ks4[] ks4VarArr = (ks4[]) spanned.getSpans(0, spanned.length(), ks4.class);
            int length = ks4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                ks4 ks4Var = ks4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ks4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (ks4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(ks4Var);
                    int spanEnd = r4.getSpanEnd(ks4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = hi6.A(ks4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = ks4Var.a;
                        }
                        r4.removeSpan(ks4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new ks4(ks4Var, z), spanStart, str.length() + spanStart, 33);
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
        vwb vwbVar = this.c;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public ks4(String str, vwb vwbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = vwbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
