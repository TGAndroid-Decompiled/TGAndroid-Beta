package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class ceb extends b81 {
    public final h8c T;
    public String U;
    public int V;

    public ceb(Context context, h8c h8cVar) {
        super(context);
        this.T = h8cVar;
        n9c.X(this, l8c.A6, h8cVar);
        setTextSize(1, 14.0f);
        setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
    }

    public final void e(String str, int i, zab zabVar) {
        s89 s89Var;
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u24.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String R0 = fc.R0(i);
        if (zabVar != null) {
            s89Var = new s89(this, zabVar, i, (byte) 16);
        } else {
            s89Var = null;
        }
        append.append((CharSequence) c81.b(R0, s89Var, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
