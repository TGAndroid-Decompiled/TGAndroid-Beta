package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class nq4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final urb c;
    public final boolean d;

    public nq4(nq4 nq4Var, boolean z) {
        super(nq4Var.a);
        this.a = nq4Var.a;
        this.b = nq4Var.b;
        this.c = nq4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            nq4[] nq4VarArr = (nq4[]) spanned.getSpans(0, spanned.length(), nq4.class);
            int length = nq4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                nq4 nq4Var = nq4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = nq4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (nq4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(nq4Var);
                    int spanEnd = r4.getSpanEnd(nq4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = ve6.A(nq4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = nq4Var.a;
                        }
                        r4.removeSpan(nq4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new nq4(nq4Var, z), spanStart, str.length() + spanStart, 33);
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
        urb urbVar = this.c;
        if (urbVar != null) {
            urbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public nq4(String str, urb urbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = urbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
