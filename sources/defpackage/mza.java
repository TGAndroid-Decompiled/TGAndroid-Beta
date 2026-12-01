package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class mza extends k51 {
    public final ysb Q;
    public String R;
    public int S;

    public mza(Context context, ysb ysbVar) {
        super(context);
        this.Q = ysbVar;
        aub.X(this, ctb.G6, ysbVar);
        setTextSize(1, 14.0f);
        setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
    }

    public final void e(String str, int i, mwa mwaVar) {
        q79 q79Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(zw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String I0 = bc.I0(i);
        if (mwaVar != null) {
            q79Var = new q79(this, mwaVar, i, (byte) 13);
        } else {
            q79Var = null;
        }
        append.append((CharSequence) l51.b(I0, q79Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
