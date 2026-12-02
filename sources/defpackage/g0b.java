package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class g0b extends w51 {
    public final stb Q;
    public String R;
    public int S;

    public g0b(Context context, stb stbVar) {
        super(context);
        this.Q = stbVar;
        vub.X(this, xtb.G6, stbVar);
        setTextSize(1, 14.0f);
        setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
    }

    public final void e(String str, int i, gxa gxaVar) {
        q49 q49Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String J0 = cc.J0(i);
        if (gxaVar != null) {
            q49Var = new q49(this, gxaVar, i, (byte) 14);
        } else {
            q49Var = null;
        }
        append.append((CharSequence) x51.b(J0, q49Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
