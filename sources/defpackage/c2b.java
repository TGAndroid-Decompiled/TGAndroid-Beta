package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class c2b extends c61 {
    public final nvb Q;
    public String R;
    public int S;

    public c2b(Context context, nvb nvbVar) {
        super(context);
        this.Q = nvbVar;
        qwb.X(this, svb.G6, nvbVar);
        setTextSize(1, 14.0f);
        setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
    }

    public final void e(String str, int i, dza dzaVar) {
        j69 j69Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yx3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String J0 = ec.J0(i);
        if (dzaVar != null) {
            j69Var = new j69(this, dzaVar, i, (byte) 14);
        } else {
            j69Var = null;
        }
        append.append((CharSequence) d61.b(J0, j69Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
