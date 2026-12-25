package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class ddb extends z71 {
    public final z6c T;
    public String U;
    public int V;

    public ddb(Context context, z6c z6cVar) {
        super(context);
        this.T = z6cVar;
        f8c.X(this, d7c.A6, z6cVar);
        setTextSize(1, 14.0f);
        setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
    }

    public final void e(String str, int i, aab aabVar) {
        v79 v79Var;
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s24.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String R0 = fc.R0(i);
        if (aabVar != null) {
            v79Var = new v79(this, aabVar, i, (byte) 16);
        } else {
            v79Var = null;
        }
        append.append((CharSequence) a81.b(R0, v79Var, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
