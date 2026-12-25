package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class t51 extends p41 {
    public final df0 a;
    public final tj6 b;
    public final tj6 c;
    public final LinearLayout d;

    public t51(z6c z6cVar, Context context, boolean z) {
        super(context, z6cVar);
        a51 a51Var;
        df0 df0Var = new df0(context, false);
        this.a = df0Var;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(18.0f));
        addView(df0Var, eff.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            a51Var = new a51(context, null, (byte) 1);
            this.b = a51Var;
            v28.i(a51Var);
            a51Var.setTypeface(Typeface.SANS_SERIF);
            a51Var.setTextSize(1, 15.0f);
            a51Var.setEllipsize(TextUtils.TruncateAt.END);
            a51Var.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
            a51Var.setGravity(uo6.a0 ? 5 : 3);
            addView(a51Var, eff.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, eff.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            a51 a51Var2 = new a51(context, null, (byte) 2);
            this.b = a51Var2;
            v28.i(a51Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            a51Var2.setTypeface(typeface);
            a51Var2.setTextSize(1, 14.0f);
            a51Var2.setTypeface(cn.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            a51Var2.setEllipsize(truncateAt);
            a51Var2.setMaxLines(1);
            linearLayout.addView(a51Var2);
            tj6 tj6Var = new tj6(context, null);
            this.c = tj6Var;
            tj6Var.setTypeface(typeface);
            tj6Var.setTextSize(1, 12.0f);
            tj6Var.setEllipsize(truncateAt);
            tj6Var.setSingleLine(false);
            tj6Var.setMaxLines(3);
            f8c.G(tj6Var, d7c.pj, z6cVar);
            linearLayout.addView(tj6Var, eff.t(-2, -2, 0, 0, 0, 0, 0));
            a51Var = a51Var2;
        }
        f8c.G(a51Var, d7c.pj, z6cVar);
        setTextColor(getThemedColor(d7c.qj));
        setBackground(getThemedColor(d7c.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        tj6 tj6Var = this.c;
        if (tj6Var != null) {
            tj6Var.setTextColor(i);
        }
    }
}
