package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class d41 extends z21 {
    public final sd0 a;
    public final gd6 b;
    public final gd6 c;
    public final LinearLayout d;

    public d41(ayb aybVar, Context context, boolean z) {
        super(context, aybVar);
        k31 k31Var;
        sd0 sd0Var = new sd0(context, false);
        this.a = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        addView(sd0Var, j3f.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            k31Var = new k31(context, null, (byte) 1);
            this.b = k31Var;
            sv7.i(k31Var);
            k31Var.setTypeface(Typeface.SANS_SERIF);
            k31Var.setTextSize(1, 15.0f);
            k31Var.setEllipsize(TextUtils.TruncateAt.END);
            k31Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            k31Var.setGravity(ii6.a0 ? 5 : 3);
            addView(k31Var, j3f.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, j3f.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            k31 k31Var2 = new k31(context, null, (byte) 2);
            this.b = k31Var2;
            sv7.i(k31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            k31Var2.setTypeface(typeface);
            k31Var2.setTextSize(1, 14.0f);
            k31Var2.setTypeface(bm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            k31Var2.setEllipsize(truncateAt);
            k31Var2.setMaxLines(1);
            linearLayout.addView(k31Var2);
            gd6 gd6Var = new gd6(context, null);
            this.c = gd6Var;
            gd6Var.setTypeface(typeface);
            gd6Var.setTextSize(1, 12.0f);
            gd6Var.setEllipsize(truncateAt);
            gd6Var.setSingleLine(false);
            gd6Var.setMaxLines(3);
            gzb.G(gd6Var, eyb.pj, aybVar);
            linearLayout.addView(gd6Var, j3f.t(-2, -2, 0, 0, 0, 0, 0));
            k31Var = k31Var2;
        }
        gzb.G(k31Var, eyb.pj, aybVar);
        setTextColor(getThemedColor(eyb.qj));
        setBackground(getThemedColor(eyb.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        gd6 gd6Var = this.c;
        if (gd6Var != null) {
            gd6Var.setTextColor(i);
        }
    }
}
