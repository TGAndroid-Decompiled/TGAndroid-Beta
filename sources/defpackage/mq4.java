package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class mq4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final rrb c;
    public final boolean d;

    public mq4(mq4 mq4Var, boolean z) {
        super(mq4Var.a);
        this.a = mq4Var.a;
        this.b = mq4Var.b;
        this.c = mq4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            mq4[] mq4VarArr = (mq4[]) spanned.getSpans(0, spanned.length(), mq4.class);
            int length = mq4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                mq4 mq4Var = mq4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = mq4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (mq4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(mq4Var);
                    int spanEnd = r4.getSpanEnd(mq4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = ue6.A(mq4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = mq4Var.a;
                        }
                        r4.removeSpan(mq4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new mq4(mq4Var, z), spanStart, str.length() + spanStart, 33);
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
        rrb rrbVar = this.c;
        if (rrbVar != null) {
            rrbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public mq4(String str, rrb rrbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = rrbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
