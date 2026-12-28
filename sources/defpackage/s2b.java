package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class s2b extends r61 {
    public final wie T;
    public String U;
    public int V;

    public s2b(Context context, wie wieVar) {
        super(context);
        this.T = wieVar;
        cke.X(this, aje.A6, wieVar);
        setTextSize(1, 14.0f);
        setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
    }

    public final void f(String str, int i, tza tzaVar) {
        wz8 wz8Var;
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nz3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String R0 = dc.R0(i);
        if (tzaVar != null) {
            wz8Var = new wz8(this, tzaVar, i, (byte) 18);
        } else {
            wz8Var = null;
        }
        append.append((CharSequence) s61.b(R0, wz8Var, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
