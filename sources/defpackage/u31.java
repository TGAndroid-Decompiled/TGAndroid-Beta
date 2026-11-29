package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class u31 extends q21 {
    public final jd0 a;
    public final n86 b;
    public final n86 c;
    public final LinearLayout d;

    public u31(wqb wqbVar, Context context, boolean z) {
        super(context, wqbVar);
        b31 b31Var;
        jd0 jd0Var = new jd0(context, false);
        this.a = jd0Var;
        jd0Var.setStyle(11);
        jd0Var.setAvatarsTextSize(hm.L(18.0f));
        addView(jd0Var, dve.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            b31Var = new b31(context, null, (byte) 1);
            this.b = b31Var;
            op7.i(b31Var);
            b31Var.setTypeface(Typeface.SANS_SERIF);
            b31Var.setTextSize(1, 15.0f);
            b31Var.setEllipsize(TextUtils.TruncateAt.END);
            b31Var.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
            b31Var.setGravity(nd6.a0 ? 5 : 3);
            addView(b31Var, dve.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, dve.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            b31 b31Var2 = new b31(context, null, (byte) 2);
            this.b = b31Var2;
            op7.i(b31Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            b31Var2.setTypeface(typeface);
            b31Var2.setTextSize(1, 14.0f);
            b31Var2.setTypeface(hm.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            b31Var2.setEllipsize(truncateAt);
            b31Var2.setMaxLines(1);
            linearLayout.addView(b31Var2);
            n86 n86Var = new n86(context, null);
            this.c = n86Var;
            n86Var.setTypeface(typeface);
            n86Var.setTextSize(1, 12.0f);
            n86Var.setEllipsize(truncateAt);
            n86Var.setSingleLine(false);
            n86Var.setMaxLines(3);
            asb.G(n86Var, brb.xj, wqbVar);
            linearLayout.addView(n86Var, dve.t(-2, -2, 0, 0, 0, 0, 0));
            b31Var = b31Var2;
        }
        asb.G(b31Var, brb.xj, wqbVar);
        setTextColor(getThemedColor(brb.yj));
        setBackground(getThemedColor(brb.wj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        n86 n86Var = this.c;
        if (n86Var != null) {
            n86Var.setTextColor(i);
        }
    }
}
