package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class f0b extends w51 {
    public final rtb Q;
    public String R;
    public int S;

    public f0b(Context context, rtb rtbVar) {
        super(context);
        this.Q = rtbVar;
        uub.X(this, wtb.G6, rtbVar);
        setTextSize(1, 14.0f);
        setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
    }

    public final void e(String str, int i, fxa fxaVar) {
        p49 p49Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String J0 = cc.J0(i);
        if (fxaVar != null) {
            p49Var = new p49(this, fxaVar, i, (byte) 14);
        } else {
            p49Var = null;
        }
        append.append((CharSequence) x51.b(J0, p49Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
