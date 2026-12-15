package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class e4b extends k61 {
    public final rxb Q;
    public String R;
    public int S;

    public e4b(Context context, rxb rxbVar) {
        super(context);
        this.Q = rxbVar;
        xyb.X(this, vxb.A6, rxbVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, d1b d1bVar) {
        i09 i09Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oy3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String K0 = fc.K0(i);
        if (d1bVar != null) {
            i09Var = new i09(this, d1bVar, i, (byte) 16);
        } else {
            i09Var = null;
        }
        append.append((CharSequence) l61.b(K0, i09Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
