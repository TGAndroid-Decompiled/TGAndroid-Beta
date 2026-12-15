package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class d41 extends z21 {
    public final sd0 a;
    public final dd6 b;
    public final dd6 c;
    public final LinearLayout d;

    public d41(rxb rxbVar, Context context, boolean z) {
        super(context, rxbVar);
        k31 k31Var;
        sd0 sd0Var = new sd0(context, false);
        this.a = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        addView(sd0Var, x2f.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            k31Var = new k31(context, null, (byte) 1);
            this.b = k31Var;
            ov7.i(k31Var);
            k31Var.setTypeface(Typeface.SANS_SERIF);
            k31Var.setTextSize(1, 15.0f);
            k31Var.setEllipsize(TextUtils.TruncateAt.END);
            k31Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            k31Var.setGravity(fi6.a0 ? 5 : 3);
            addView(k31Var, x2f.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, x2f.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            k31 k31Var2 = new k31(context, null, (byte) 2);
            this.b = k31Var2;
            ov7.i(k31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            k31Var2.setTypeface(typeface);
            k31Var2.setTextSize(1, 14.0f);
            k31Var2.setTypeface(bm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            k31Var2.setEllipsize(truncateAt);
            k31Var2.setMaxLines(1);
            linearLayout.addView(k31Var2);
            dd6 dd6Var = new dd6(context, null);
            this.c = dd6Var;
            dd6Var.setTypeface(typeface);
            dd6Var.setTextSize(1, 12.0f);
            dd6Var.setEllipsize(truncateAt);
            dd6Var.setSingleLine(false);
            dd6Var.setMaxLines(3);
            xyb.G(dd6Var, vxb.pj, rxbVar);
            linearLayout.addView(dd6Var, x2f.t(-2, -2, 0, 0, 0, 0, 0));
            k31Var = k31Var2;
        }
        xyb.G(k31Var, vxb.pj, rxbVar);
        setTextColor(getThemedColor(vxb.qj));
        setBackground(getThemedColor(vxb.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        dd6 dd6Var = this.c;
        if (dd6Var != null) {
            dd6Var.setTextColor(i);
        }
    }
}
