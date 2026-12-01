package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class jza extends k51 {
    public final vsb Q;
    public String R;
    public int S;

    public jza(Context context, vsb vsbVar) {
        super(context);
        this.Q = vsbVar;
        xtb.X(this, zsb.G6, vsbVar);
        setTextSize(1, 14.0f);
        setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
    }

    public final void e(String str, int i, jwa jwaVar) {
        n79 n79Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String I0 = bc.I0(i);
        if (jwaVar != null) {
            n79Var = new n79(this, jwaVar, i, (byte) 13);
        } else {
            n79Var = null;
        }
        append.append((CharSequence) l51.b(I0, n79Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
