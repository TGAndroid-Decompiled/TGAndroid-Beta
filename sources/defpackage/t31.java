package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class t31 extends p21 {
    public final hd0 a;
    public final oa6 b;
    public final oa6 c;
    public final LinearLayout d;

    public t31(stb stbVar, Context context, boolean z) {
        super(context, stbVar);
        a31 a31Var;
        hd0 hd0Var = new hd0(context, false);
        this.a = hd0Var;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(18.0f));
        addView(hd0Var, sye.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            a31Var = new a31(context, null, (byte) 1);
            this.b = a31Var;
            es7.i(a31Var);
            a31Var.setTypeface(Typeface.SANS_SERIF);
            a31Var.setTextSize(1, 15.0f);
            a31Var.setEllipsize(TextUtils.TruncateAt.END);
            a31Var.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
            a31Var.setGravity(qf6.a0 ? 5 : 3);
            addView(a31Var, sye.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, sye.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            a31 a31Var2 = new a31(context, null, (byte) 2);
            this.b = a31Var2;
            es7.i(a31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            a31Var2.setTypeface(typeface);
            a31Var2.setTextSize(1, 14.0f);
            a31Var2.setTypeface(pl.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            a31Var2.setEllipsize(truncateAt);
            a31Var2.setMaxLines(1);
            linearLayout.addView(a31Var2);
            oa6 oa6Var = new oa6(context, null);
            this.c = oa6Var;
            oa6Var.setTypeface(typeface);
            oa6Var.setTextSize(1, 12.0f);
            oa6Var.setEllipsize(truncateAt);
            oa6Var.setSingleLine(false);
            oa6Var.setMaxLines(3);
            uub.G(oa6Var, wtb.xj, stbVar);
            linearLayout.addView(oa6Var, sye.t(-2, -2, 0, 0, 0, 0, 0));
            a31Var = a31Var2;
        }
        uub.G(a31Var, wtb.xj, stbVar);
        setTextColor(getThemedColor(wtb.yj));
        setBackground(getThemedColor(wtb.wj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        oa6 oa6Var = this.c;
        if (oa6Var != null) {
            oa6Var.setTextColor(i);
        }
    }
}
