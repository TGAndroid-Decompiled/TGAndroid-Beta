package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class v41 extends r31 {
    public final de0 a;
    public final mi6 b;
    public final mi6 c;
    public final LinearLayout d;

    public v41(f6c f6cVar, Context context, boolean z) {
        super(context, f6cVar);
        c41 c41Var;
        de0 de0Var = new de0(context, false);
        this.a = de0Var;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(cm.M(18.0f));
        addView(de0Var, zdf.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            c41Var = new c41(context, null, (byte) 1);
            this.b = c41Var;
            v18.i(c41Var);
            c41Var.setTypeface(Typeface.SANS_SERIF);
            c41Var.setTextSize(1, 15.0f);
            c41Var.setEllipsize(TextUtils.TruncateAt.END);
            c41Var.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
            c41Var.setGravity(on6.a0 ? 5 : 3);
            addView(c41Var, zdf.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, zdf.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            c41 c41Var2 = new c41(context, null, (byte) 2);
            this.b = c41Var2;
            v18.i(c41Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            c41Var2.setTypeface(typeface);
            c41Var2.setTextSize(1, 14.0f);
            c41Var2.setTypeface(cm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            c41Var2.setEllipsize(truncateAt);
            c41Var2.setMaxLines(1);
            linearLayout.addView(c41Var2);
            mi6 mi6Var = new mi6(context, null);
            this.c = mi6Var;
            mi6Var.setTypeface(typeface);
            mi6Var.setTextSize(1, 12.0f);
            mi6Var.setEllipsize(truncateAt);
            mi6Var.setSingleLine(false);
            mi6Var.setMaxLines(3);
            m7c.G(mi6Var, j6c.pj, f6cVar);
            linearLayout.addView(mi6Var, zdf.t(-2, -2, 0, 0, 0, 0, 0));
            c41Var = c41Var2;
        }
        m7c.G(c41Var, j6c.pj, f6cVar);
        setTextColor(getThemedColor(j6c.qj));
        setBackground(getThemedColor(j6c.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        mi6 mi6Var = this.c;
        if (mi6Var != null) {
            mi6Var.setTextColor(i);
        }
    }
}
