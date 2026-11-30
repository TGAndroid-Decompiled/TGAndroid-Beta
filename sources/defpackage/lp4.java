package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class lp4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final hpb c;
    public final boolean d;

    public lp4(lp4 lp4Var, boolean z) {
        super(lp4Var.a);
        this.a = lp4Var.a;
        this.b = lp4Var.b;
        this.c = lp4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            lp4[] lp4VarArr = (lp4[]) spanned.getSpans(0, spanned.length(), lp4.class);
            int length = lp4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                lp4 lp4Var = lp4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = lp4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (lp4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(lp4Var);
                    int spanEnd = r4.getSpanEnd(lp4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = sc6.A(lp4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = lp4Var.a;
                        }
                        r4.removeSpan(lp4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new lp4(lp4Var, z), spanStart, str.length() + spanStart, 33);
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
        hpb hpbVar = this.c;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public lp4(String str, hpb hpbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = hpbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
