package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class a41 extends w21 {
    public final sd0 a;
    public final ud6 b;
    public final ud6 c;
    public final LinearLayout d;

    public a41(k0c k0cVar, Context context, boolean z) {
        super(context, k0cVar);
        h31 h31Var;
        sd0 sd0Var = new sd0(context, false);
        this.a = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        addView(sd0Var, o6f.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            h31Var = new h31(context, null, (byte) 1);
            this.b = h31Var;
            xw7.i(h31Var);
            h31Var.setTypeface(Typeface.SANS_SERIF);
            h31Var.setTextSize(1, 15.0f);
            h31Var.setEllipsize(TextUtils.TruncateAt.END);
            h31Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            h31Var.setGravity(wi6.a0 ? 5 : 3);
            addView(h31Var, o6f.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, o6f.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            h31 h31Var2 = new h31(context, null, (byte) 2);
            this.b = h31Var2;
            xw7.i(h31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            h31Var2.setTypeface(typeface);
            h31Var2.setTextSize(1, 14.0f);
            h31Var2.setTypeface(bm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            h31Var2.setEllipsize(truncateAt);
            h31Var2.setMaxLines(1);
            linearLayout.addView(h31Var2);
            ud6 ud6Var = new ud6(context, null);
            this.c = ud6Var;
            ud6Var.setTypeface(typeface);
            ud6Var.setTextSize(1, 12.0f);
            ud6Var.setEllipsize(truncateAt);
            ud6Var.setSingleLine(false);
            ud6Var.setMaxLines(3);
            r1c.G(ud6Var, p0c.pj, k0cVar);
            linearLayout.addView(ud6Var, o6f.t(-2, -2, 0, 0, 0, 0, 0));
            h31Var = h31Var2;
        }
        r1c.G(h31Var, p0c.pj, k0cVar);
        setTextColor(getThemedColor(p0c.qj));
        setBackground(getThemedColor(p0c.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        ud6 ud6Var = this.c;
        if (ud6Var != null) {
            ud6Var.setTextColor(i);
        }
    }
}
