package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class iya extends z41 {
    public final trb Q;
    public String R;
    public int S;

    public iya(Context context, trb trbVar) {
        super(context);
        this.Q = trbVar;
        vsb.X(this, xrb.G6, trbVar);
        setTextSize(1, 14.0f);
        setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
    }

    public final void e(String str, int i, iva ivaVar) {
        o69 o69Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String I0 = cc.I0(i);
        if (ivaVar != null) {
            o69Var = new o69(this, ivaVar, i, (byte) 13);
        } else {
            o69Var = null;
        }
        append.append((CharSequence) a51.b(I0, o69Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
