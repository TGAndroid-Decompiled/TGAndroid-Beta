package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class v21 extends r11 {
    public final jc0 a;
    public final v86 b;
    public final v86 c;
    public final LinearLayout d;

    public v21(trb trbVar, Context context, boolean z) {
        super(context, trbVar);
        c21 c21Var;
        jc0 jc0Var = new jc0(context, false);
        this.a = jc0Var;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(hl.M(18.0f));
        addView(jc0Var, rwe.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            c21Var = new c21(context, null, (byte) 1);
            this.b = c21Var;
            lq7.i(c21Var);
            c21Var.setTypeface(Typeface.SANS_SERIF);
            c21Var.setTextSize(1, 15.0f);
            c21Var.setEllipsize(TextUtils.TruncateAt.END);
            c21Var.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
            c21Var.setGravity(xd6.a0 ? 5 : 3);
            addView(c21Var, rwe.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, rwe.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            c21 c21Var2 = new c21(context, null, (byte) 2);
            this.b = c21Var2;
            lq7.i(c21Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            c21Var2.setTypeface(typeface);
            c21Var2.setTextSize(1, 14.0f);
            c21Var2.setTypeface(hl.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            c21Var2.setEllipsize(truncateAt);
            c21Var2.setMaxLines(1);
            linearLayout.addView(c21Var2);
            v86 v86Var = new v86(context, null);
            this.c = v86Var;
            v86Var.setTypeface(typeface);
            v86Var.setTextSize(1, 12.0f);
            v86Var.setEllipsize(truncateAt);
            v86Var.setSingleLine(false);
            v86Var.setMaxLines(3);
            vsb.G(v86Var, xrb.xj, trbVar);
            linearLayout.addView(v86Var, rwe.t(-2, -2, 0, 0, 0, 0, 0));
            c21Var = c21Var2;
        }
        vsb.G(c21Var, xrb.xj, trbVar);
        setTextColor(getThemedColor(xrb.yj));
        setBackground(getThemedColor(xrb.wj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        v86 v86Var = this.c;
        if (v86Var != null) {
            v86Var.setTextColor(i);
        }
    }
}
