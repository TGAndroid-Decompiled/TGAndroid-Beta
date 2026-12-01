package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class nza extends k51 {
    public final atb Q;
    public String R;
    public int S;

    public nza(Context context, atb atbVar) {
        super(context);
        this.Q = atbVar;
        cub.X(this, etb.G6, atbVar);
        setTextSize(1, 14.0f);
        setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
    }

    public final void e(String str, int i, nwa nwaVar) {
        z39 z39Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String J0 = bc.J0(i);
        if (nwaVar != null) {
            z39Var = new z39(this, nwaVar, i, (byte) 14);
        } else {
            z39Var = null;
        }
        append.append((CharSequence) l51.b(J0, z39Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
