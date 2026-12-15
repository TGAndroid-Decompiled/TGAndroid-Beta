package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class k4b extends k61 {
    public final cyb Q;
    public String R;
    public int S;

    public k4b(Context context, cyb cybVar) {
        super(context);
        this.Q = cybVar;
        izb.X(this, gyb.A6, cybVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, j1b j1bVar) {
        ly8 ly8Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ry3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String K0 = fc.K0(i);
        if (j1bVar != null) {
            ly8Var = new ly8(this, j1bVar, i, (byte) 17);
        } else {
            ly8Var = null;
        }
        append.append((CharSequence) l61.b(K0, ly8Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
