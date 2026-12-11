package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class s2b extends h61 {
    public final ewb Q;
    public String R;
    public int S;

    public s2b(Context context, ewb ewbVar) {
        super(context);
        this.Q = ewbVar;
        hxb.X(this, jwb.G6, ewbVar);
        setTextSize(1, 14.0f);
        setPadding(0, am.M(4.0f), 0, am.M(4.0f));
    }

    public final void e(String str, int i, sza szaVar) {
        hz8 hz8Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ay3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String K0 = ec.K0(i);
        if (szaVar != null) {
            hz8Var = new hz8(this, szaVar, i, (byte) 16);
        } else {
            hz8Var = null;
        }
        append.append((CharSequence) i61.b(K0, hz8Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
