package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class s31 extends o21 {
    public final gd0 a;
    public final na6 b;
    public final na6 c;
    public final LinearLayout d;

    public s31(stb stbVar, Context context, boolean z) {
        super(context, stbVar);
        z21 z21Var;
        gd0 gd0Var = new gd0(context, false);
        this.a = gd0Var;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(18.0f));
        addView(gd0Var, tye.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            z21Var = new z21(context, null, (byte) 1);
            this.b = z21Var;
            es7.i(z21Var);
            z21Var.setTypeface(Typeface.SANS_SERIF);
            z21Var.setTextSize(1, 15.0f);
            z21Var.setEllipsize(TextUtils.TruncateAt.END);
            z21Var.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
            z21Var.setGravity(pf6.a0 ? 5 : 3);
            addView(z21Var, tye.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, tye.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            z21 z21Var2 = new z21(context, null, (byte) 2);
            this.b = z21Var2;
            es7.i(z21Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            z21Var2.setTypeface(typeface);
            z21Var2.setTextSize(1, 14.0f);
            z21Var2.setTypeface(ol.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            z21Var2.setEllipsize(truncateAt);
            z21Var2.setMaxLines(1);
            linearLayout.addView(z21Var2);
            na6 na6Var = new na6(context, null);
            this.c = na6Var;
            na6Var.setTypeface(typeface);
            na6Var.setTextSize(1, 12.0f);
            na6Var.setEllipsize(truncateAt);
            na6Var.setSingleLine(false);
            na6Var.setMaxLines(3);
            vub.G(na6Var, xtb.xj, stbVar);
            linearLayout.addView(na6Var, tye.t(-2, -2, 0, 0, 0, 0, 0));
            z21Var = z21Var2;
        }
        vub.G(z21Var, xtb.xj, stbVar);
        setTextColor(getThemedColor(xtb.yj));
        setBackground(getThemedColor(xtb.wj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        na6 na6Var = this.c;
        if (na6Var != null) {
            na6Var.setTextColor(i);
        }
    }
}
