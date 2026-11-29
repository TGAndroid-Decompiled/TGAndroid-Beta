package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class ixa extends y51 {
    public final wqb Q;
    public String R;
    public int S;

    public ixa(Context context, wqb wqbVar) {
        super(context);
        this.Q = wqbVar;
        asb.X(this, brb.G6, wqbVar);
        setTextSize(1, 14.0f);
        setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
    }

    public final void e(String str, int i, jua juaVar) {
        p59 p59Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uw3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String J0 = cc.J0(i);
        if (juaVar != null) {
            p59Var = new p59(this, juaVar, i, (byte) 13);
        } else {
            p59Var = null;
        }
        append.append((CharSequence) z51.b(J0, p59Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
