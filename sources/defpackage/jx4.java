package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class jx4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final v5c c;
    public final boolean d;

    public jx4(jx4 jx4Var, boolean z) {
        super(jx4Var.a);
        this.a = jx4Var.a;
        this.b = jx4Var.b;
        this.c = jx4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            jx4[] jx4VarArr = (jx4[]) spanned.getSpans(0, spanned.length(), jx4.class);
            int length = jx4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                jx4 jx4Var = jx4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = jx4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (jx4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(jx4Var);
                    int spanEnd = r4.getSpanEnd(jx4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = uo6.A(jx4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = jx4Var.a;
                        }
                        r4.removeSpan(jx4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new jx4(jx4Var, z), spanStart, str.length() + spanStart, 33);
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
        v5c v5cVar = this.c;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public jx4(String str, v5c v5cVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = v5cVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
