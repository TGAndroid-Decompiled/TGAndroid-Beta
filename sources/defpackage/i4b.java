package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class i4b extends k61 {
    public final ayb Q;
    public String R;
    public int S;

    public i4b(Context context, ayb aybVar) {
        super(context);
        this.Q = aybVar;
        gzb.X(this, eyb.A6, aybVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, h1b h1bVar) {
        jy8 jy8Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ry3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String K0 = fc.K0(i);
        if (h1bVar != null) {
            jy8Var = new jy8(this, h1bVar, i, (byte) 17);
        } else {
            jy8Var = null;
        }
        append.append((CharSequence) l61.b(K0, jy8Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
