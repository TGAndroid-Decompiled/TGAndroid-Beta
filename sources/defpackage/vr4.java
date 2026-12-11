package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class vr4 extends URLSpan {
    public static final int e = 0;
    public final String a;
    public final TLRPC.TL_messageEntityFormattedDate b;
    public final bvb c;
    public final boolean d;

    public vr4(vr4 vr4Var, boolean z) {
        super(vr4Var.a);
        this.a = vr4Var.a;
        this.b = vr4Var.b;
        this.c = vr4Var.c;
        this.d = z;
    }

    public static CharSequence a(CharSequence charSequence, boolean z) {
        String str;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            vr4[] vr4VarArr = (vr4[]) spanned.getSpans(0, spanned.length(), vr4.class);
            int length = vr4VarArr.length;
            ?? r4 = 0;
            int i = 0;
            while (i < length) {
                vr4 vr4Var = vr4VarArr[i];
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = vr4Var.b;
                if (tL_messageEntityFormattedDate.flags != 0 && (vr4Var.d != z || (z && tL_messageEntityFormattedDate.relative))) {
                    if (r4 == 0) {
                        charSequence = new SpannableStringBuilder(spanned);
                        r4 = charSequence;
                    }
                    int spanStart = r4.getSpanStart(vr4Var);
                    int spanEnd = r4.getSpanEnd(vr4Var);
                    if (spanStart >= 0 && spanEnd >= spanStart) {
                        if (z) {
                            str = jh6.A(vr4Var.b, System.currentTimeMillis(), Locale.getDefault(), false);
                        } else {
                            str = vr4Var.a;
                        }
                        r4.removeSpan(vr4Var);
                        r4.replace(spanStart, spanEnd, str);
                        r4.setSpan(new vr4(vr4Var, z), spanStart, str.length() + spanStart, 33);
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
        bvb bvbVar = this.c;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        }
        if (i == color) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setUnderlineText(z);
    }

    public vr4(String str, bvb bvbVar, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        super(str);
        this.a = str;
        this.b = tL_messageEntityFormattedDate;
        this.c = bvbVar;
        this.d = false;
    }

    @Override
    public final void onClick(View view) {
    }
}
