package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class fcb extends b71 {
    public final f6c T;
    public String U;
    public int V;

    public fcb(Context context, f6c f6cVar) {
        super(context);
        this.T = f6cVar;
        m7c.X(this, j6c.A6, f6cVar);
        setTextSize(1, 14.0f);
        setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
    }

    public final void e(String str, int i, b9b b9bVar) {
        e59 e59Var;
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m14.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String R0 = fc.R0(i);
        if (b9bVar != null) {
            e59Var = new e59(this, b9bVar, i, (byte) 17);
        } else {
            e59Var = null;
        }
        append.append((CharSequence) c71.b(R0, e59Var, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
