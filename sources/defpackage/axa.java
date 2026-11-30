package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class axa extends z41 {
    public final kqb Q;
    public String R;
    public int S;

    public axa(Context context, kqb kqbVar) {
        super(context);
        this.Q = kqbVar;
        nrb.X(this, pqb.G6, kqbVar);
        setTextSize(1, 14.0f);
        setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
    }

    public final void e(String str, int i, aua auaVar) {
        i59 i59Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yv3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String I0 = bc.I0(i);
        if (auaVar != null) {
            i59Var = new i59(this, auaVar, i, (byte) 13);
        } else {
            i59Var = null;
        }
        append.append((CharSequence) a51.b(I0, i59Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
