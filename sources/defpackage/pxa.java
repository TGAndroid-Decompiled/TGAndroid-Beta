package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class pxa extends g61 {
    public final wue T;
    public String U;
    public int V;

    public pxa(Context context, wue wueVar) {
        super(context);
        this.T = wueVar;
        bwe.X(this, ave.A6, wueVar);
        setTextSize(1, 14.0f);
        setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
    }

    public final void f(String str, int i, ava avaVar) {
        lw8 lw8Var;
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String R0 = fc.R0(i);
        if (avaVar != null) {
            lw8Var = new lw8(this, avaVar, i, (byte) 16);
        } else {
            lw8Var = null;
        }
        append.append((CharSequence) h61.b(R0, lw8Var, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
