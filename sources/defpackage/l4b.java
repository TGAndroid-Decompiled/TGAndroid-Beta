package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class l4b extends s61 {
    public final ule T;
    public String U;
    public int V;

    public l4b(Context context, ule uleVar) {
        super(context);
        this.T = uleVar;
        ane.X(this, yle.A6, uleVar);
        setTextSize(1, 14.0f);
        setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
    }

    public final void f(String str, int i, n1b n1bVar) {
        n19 n19Var;
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oz3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String R0 = dc.R0(i);
        if (n1bVar != null) {
            n19Var = new n19(this, n1bVar, i, (byte) 16);
        } else {
            n19Var = null;
        }
        append.append((CharSequence) t61.b(R0, n19Var, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
