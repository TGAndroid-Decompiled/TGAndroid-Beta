package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class e6b extends h61 {
    public final k0c Q;
    public String R;
    public int S;

    public e6b(Context context, k0c k0cVar) {
        super(context);
        this.Q = k0cVar;
        r1c.X(this, p0c.A6, k0cVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, e3b e3bVar) {
        b29 b29Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sy3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String K0 = fc.K0(i);
        if (e3bVar != null) {
            b29Var = new b29(this, e3bVar, i, (byte) 16);
        } else {
            b29Var = null;
        }
        append.append((CharSequence) i61.b(K0, b29Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
