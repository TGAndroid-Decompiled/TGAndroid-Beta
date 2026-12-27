package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
public final class p51 extends l41 {
    public final bf0 a;
    public final pj6 b;
    public final pj6 c;
    public final LinearLayout d;

    public p51(krd krdVar, Context context, boolean z) {
        super(context, krdVar);
        w41 w41Var;
        bf0 bf0Var = new bf0(context, false);
        this.a = bf0Var;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(18.0f));
        addView(bf0Var, tzg.i(56.0f, 48.0f, 8388627, 12.0f, 0.0f, 0.0f, 0.0f));
        if (!z) {
            w41Var = new w41(context, null, (byte) 1);
            this.b = w41Var;
            e38.i(w41Var);
            w41Var.setTypeface(Typeface.SANS_SERIF);
            w41Var.setTextSize(1, 15.0f);
            w41Var.setEllipsize(TextUtils.TruncateAt.END);
            w41Var.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
            w41Var.setGravity(qo6.a0 ? 5 : 3);
            addView(w41Var, tzg.i(-2.0f, -2.0f, 8388627, 70.0f, 0.0f, 12.0f, 0.0f));
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, tzg.i(-1.0f, -2.0f, 8388627, 76.0f, 6.0f, 12.0f, 6.0f));
            w41 w41Var2 = new w41(context, null, (byte) 2);
            this.b = w41Var2;
            e38.i(w41Var2);
            Typeface typeface = Typeface.SANS_SERIF;
            w41Var2.setTypeface(typeface);
            w41Var2.setTextSize(1, 14.0f);
            w41Var2.setTypeface(an.o());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            w41Var2.setEllipsize(truncateAt);
            w41Var2.setMaxLines(1);
            linearLayout.addView(w41Var2);
            pj6 pj6Var = new pj6(context, null);
            this.c = pj6Var;
            pj6Var.setTypeface(typeface);
            pj6Var.setTextSize(1, 12.0f);
            pj6Var.setEllipsize(truncateAt);
            pj6Var.setSingleLine(false);
            pj6Var.setMaxLines(3);
            qsd.G(pj6Var, ord.pj, krdVar);
            linearLayout.addView(pj6Var, tzg.t(-2, -2, 0, 0, 0, 0, 0));
            w41Var = w41Var2;
        }
        qsd.G(w41Var, ord.pj, krdVar);
        setTextColor(getThemedColor(ord.qj));
        setBackground(getThemedColor(ord.oj));
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
        pj6 pj6Var = this.c;
        if (pj6Var != null) {
            pj6Var.setTextColor(i);
        }
    }
}
