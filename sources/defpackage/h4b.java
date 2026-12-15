package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class h4b extends k61 {
    public final yxb Q;
    public String R;
    public int S;

    public h4b(Context context, yxb yxbVar) {
        super(context);
        this.Q = yxbVar;
        ezb.X(this, cyb.A6, yxbVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, g1b g1bVar) {
        iy8 iy8Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qy3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String K0 = fc.K0(i);
        if (g1bVar != null) {
            iy8Var = new iy8(this, g1bVar, i, (byte) 17);
        } else {
            iy8Var = null;
        }
        append.append((CharSequence) l61.b(K0, iy8Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
