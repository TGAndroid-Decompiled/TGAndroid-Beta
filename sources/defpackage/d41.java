package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class d41 extends z21 {
    public final rd0 a;
    public final ic6 b;
    public final ic6 c;
    public final LinearLayout d;

    public d41(iwb iwbVar, Context context, boolean z) {
        super(context, iwbVar);
        k31 k31Var;
        rd0 rd0Var = new rd0(context, false);
        this.a = rd0Var;
        rd0Var.setStyle(11);
        rd0Var.setAvatarsTextSize(bm.M(18.0f));
        addView(rd0Var, k1f.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            k31Var = new k31(context, null, (byte) 1);
            this.b = k31Var;
            dv7.i(k31Var);
            k31Var.setTypeface(Typeface.SANS_SERIF);
            k31Var.setTextSize(1, 15.0f);
            k31Var.setEllipsize(TextUtils.TruncateAt.END);
            k31Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            k31Var.setGravity(kh6.a0 ? 5 : 3);
            addView(k31Var, k1f.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, k1f.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            k31 k31Var2 = new k31(context, null, (byte) 2);
            this.b = k31Var2;
            dv7.i(k31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            k31Var2.setTypeface(typeface);
            k31Var2.setTextSize(1, 14.0f);
            k31Var2.setTypeface(bm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            k31Var2.setEllipsize(truncateAt);
            k31Var2.setMaxLines(1);
            linearLayout.addView(k31Var2);
            ic6 ic6Var = new ic6(context, null);
            this.c = ic6Var;
            ic6Var.setTypeface(typeface);
            ic6Var.setTextSize(1, 12.0f);
            ic6Var.setEllipsize(truncateAt);
            ic6Var.setSingleLine(false);
            ic6Var.setMaxLines(3);
            lxb.G(ic6Var, nwb.vj, iwbVar);
            linearLayout.addView(ic6Var, k1f.t(-2, -2, 0, 0, 0, 0, 0));
            k31Var = k31Var2;
        }
        lxb.G(k31Var, nwb.vj, iwbVar);
        setTextColor(getThemedColor(nwb.wj));
        setBackground(getThemedColor(nwb.uj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        ic6 ic6Var = this.c;
        if (ic6Var != null) {
            ic6Var.setTextColor(i);
        }
    }
}
