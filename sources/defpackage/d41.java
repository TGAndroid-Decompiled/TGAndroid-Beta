package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class d41 extends z21 {
    public final sd0 a;
    public final id6 b;
    public final id6 c;
    public final LinearLayout d;

    public d41(cyb cybVar, Context context, boolean z) {
        super(context, cybVar);
        k31 k31Var;
        sd0 sd0Var = new sd0(context, false);
        this.a = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        addView(sd0Var, l3f.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            k31Var = new k31(context, null, (byte) 1);
            this.b = k31Var;
            uv7.i(k31Var);
            k31Var.setTypeface(Typeface.SANS_SERIF);
            k31Var.setTextSize(1, 15.0f);
            k31Var.setEllipsize(TextUtils.TruncateAt.END);
            k31Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
            k31Var.setGravity(ki6.a0 ? 5 : 3);
            addView(k31Var, l3f.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, l3f.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            k31 k31Var2 = new k31(context, null, (byte) 2);
            this.b = k31Var2;
            uv7.i(k31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            k31Var2.setTypeface(typeface);
            k31Var2.setTextSize(1, 14.0f);
            k31Var2.setTypeface(bm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            k31Var2.setEllipsize(truncateAt);
            k31Var2.setMaxLines(1);
            linearLayout.addView(k31Var2);
            id6 id6Var = new id6(context, null);
            this.c = id6Var;
            id6Var.setTypeface(typeface);
            id6Var.setTextSize(1, 12.0f);
            id6Var.setEllipsize(truncateAt);
            id6Var.setSingleLine(false);
            id6Var.setMaxLines(3);
            izb.G(id6Var, gyb.pj, cybVar);
            linearLayout.addView(id6Var, l3f.t(-2, -2, 0, 0, 0, 0, 0));
            k31Var = k31Var2;
        }
        izb.G(k31Var, gyb.pj, cybVar);
        setTextColor(getThemedColor(gyb.qj));
        setBackground(getThemedColor(gyb.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        id6 id6Var = this.c;
        if (id6Var != null) {
            id6Var.setTextColor(i);
        }
    }
}
