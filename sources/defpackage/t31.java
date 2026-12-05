package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class t31 extends p21 {
    public final hd0 a;
    public final ya6 b;
    public final ya6 c;
    public final LinearLayout d;

    public t31(hvb hvbVar, Context context, boolean z) {
        super(context, hvbVar);
        a31 a31Var;
        hd0 hd0Var = new hd0(context, false);
        this.a = hd0Var;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(18.0f));
        addView(hd0Var, j0f.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            a31Var = new a31(context, null, (byte) 1);
            this.b = a31Var;
            rt7.i(a31Var);
            a31Var.setTypeface(Typeface.SANS_SERIF);
            a31Var.setTextSize(1, 15.0f);
            a31Var.setEllipsize(TextUtils.TruncateAt.END);
            a31Var.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
            a31Var.setGravity(ag6.a0 ? 5 : 3);
            addView(a31Var, j0f.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, j0f.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            a31 a31Var2 = new a31(context, null, (byte) 2);
            this.b = a31Var2;
            rt7.i(a31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            a31Var2.setTypeface(typeface);
            a31Var2.setTextSize(1, 14.0f);
            a31Var2.setTypeface(pl.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            a31Var2.setEllipsize(truncateAt);
            a31Var2.setMaxLines(1);
            linearLayout.addView(a31Var2);
            ya6 ya6Var = new ya6(context, null);
            this.c = ya6Var;
            ya6Var.setTypeface(typeface);
            ya6Var.setTextSize(1, 12.0f);
            ya6Var.setEllipsize(truncateAt);
            ya6Var.setSingleLine(false);
            ya6Var.setMaxLines(3);
            jwb.G(ya6Var, lvb.xj, hvbVar);
            linearLayout.addView(ya6Var, j0f.t(-2, -2, 0, 0, 0, 0, 0));
            a31Var = a31Var2;
        }
        jwb.G(a31Var, lvb.xj, hvbVar);
        setTextColor(getThemedColor(lvb.yj));
        setBackground(getThemedColor(lvb.wj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        ya6 ya6Var = this.c;
        if (ya6Var != null) {
            ya6Var.setTextColor(i);
        }
    }
}
