package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class v51 extends r41 {
    public final df0 a;
    public final vj6 b;
    public final vj6 c;
    public final LinearLayout d;

    public v51(h8c h8cVar, Context context, boolean z) {
        super(context, h8cVar);
        c51 c51Var;
        df0 df0Var = new df0(context, false);
        this.a = df0Var;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(18.0f));
        addView(df0Var, mgf.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            c51Var = new c51(context, null, (byte) 1);
            this.b = c51Var;
            j38.i(c51Var);
            c51Var.setTypeface(Typeface.SANS_SERIF);
            c51Var.setTextSize(1, 15.0f);
            c51Var.setEllipsize(TextUtils.TruncateAt.END);
            c51Var.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
            c51Var.setGravity(xo6.a0 ? 5 : 3);
            addView(c51Var, mgf.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, mgf.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            c51 c51Var2 = new c51(context, null, (byte) 2);
            this.b = c51Var2;
            j38.i(c51Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            c51Var2.setTypeface(typeface);
            c51Var2.setTextSize(1, 14.0f);
            c51Var2.setTypeface(cn.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            c51Var2.setEllipsize(truncateAt);
            c51Var2.setMaxLines(1);
            linearLayout.addView(c51Var2);
            vj6 vj6Var = new vj6(context, null);
            this.c = vj6Var;
            vj6Var.setTypeface(typeface);
            vj6Var.setTextSize(1, 12.0f);
            vj6Var.setEllipsize(truncateAt);
            vj6Var.setSingleLine(false);
            vj6Var.setMaxLines(3);
            n9c.G(vj6Var, l8c.pj, h8cVar);
            linearLayout.addView(vj6Var, mgf.t(-2, -2, 0, 0, 0, 0, 0));
            c51Var = c51Var2;
        }
        n9c.G(c51Var, l8c.pj, h8cVar);
        setTextColor(getThemedColor(l8c.qj));
        setBackground(getThemedColor(l8c.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        vj6 vj6Var = this.c;
        if (vj6Var != null) {
            vj6Var.setTextColor(i);
        }
    }
}
