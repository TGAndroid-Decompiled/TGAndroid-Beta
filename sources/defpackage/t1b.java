package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class t1b extends x51 {
    public final hvb Q;
    public String R;
    public int S;

    public t1b(Context context, hvb hvbVar) {
        super(context);
        this.Q = hvbVar;
        jwb.X(this, lvb.G6, hvbVar);
        setTextSize(1, 14.0f);
        setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
    }

    public final void e(String str, int i, uya uyaVar) {
        a69 a69Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ux3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String J0 = cc.J0(i);
        if (uyaVar != null) {
            a69Var = new a69(this, uyaVar, i, (byte) 14);
        } else {
            a69Var = null;
        }
        append.append((CharSequence) y51.b(J0, a69Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
